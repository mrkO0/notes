package mk.r.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class NioChatServer {
    private static final Map<String, ClientContext> clients = new ConcurrentHashMap<>();

    private static class ClientContext {
        final SocketChannel channel;
        final String clientId;
        final Selector selector;
        final Queue<ByteBuffer> writeQueue = new LinkedList<>();
        ByteBuffer currentBuffer;

        ClientContext(SocketChannel channel, String clientId, Selector selector) {
            this.channel = channel;
            this.clientId = clientId;
            this.selector = selector;
        }
    }



    /**
     * 核心事件就绪条件
     *
     * OP_ACCEPT
     *      触发场景：服务端有新链接到达
     *      客户端完成TCP三次握手后，内核将该链接放入服务端的全连接队列（accept queue）
     *      内核标记ServerSocketChannel对应的fd为EPOLLIN状态
     *
     * OP_READ
     *      触发场景：
     *           新数据到达：套接字接收缓冲区 有数据可读 ——recv buffer > 0
     *           连接关闭：客户端主动关闭连接（FIN包到达，触发read()返回 -1）
     *           半关闭：客户端调用shutdownOutput()，（触发read()返回 -1）
     *      网卡收到数据包 -> 内核协议栈处理 -> 数据存入接收缓冲区 -> 标记fd为 EPOLLIN 就绪
     *
     * OP_WRITE
     *      触发场景：
     *           发送缓冲区有空闲空间：（send buffer未满）
     *           连接首次建立（TCP握手完成可立即发送数据）
     *      当发送缓冲区 从 满 -> 未满 时，内核标记fd为 EPOLLOUT 就绪
     *      ⏰如果直接写数据未触发EAGAIN错误，通常不需要注册OP_WRITE？
     *
     *
     * 特殊场景的就绪判断
     *      边缘触发（ET）
     *           仅在缓冲区状态变化时触发一次（空 -> 满，满 -> 非满）：必须一次性处理完所有数据
     *      水平触发（LT）
     *           只要缓冲区有数据/空间，持续触发EPOLLIN/EPOLLOUT：不处理也不会丢失事件
     */
    public static void main(String[] args) throws IOException {
        Selector selector = Selector.open();
        /**
         * 1.open();
         * Linux环境中内核调用epoll_create
         *  创建一个epoll实例，创建两个数据结构：
         *      1.红黑树（存储所有需要监听的fd【File Description】）
         *      2.就绪链表（存储已就绪事件的fd）
         */
        ServerSocketChannel server = ServerSocketChannel.open();

        server.bind(new InetSocketAddress(8080));
        server.configureBlocking(false);

        /**
         * 2.register();
         * Linux环境中内核调用epoll_ctl
         * 将fd（如socket fd）和监听事件（如EPOLLIN）添加到红黑树
         * 设置回调函数，内核通过此回调函数在事件就绪时将fd加入到就绪链表
         */
        server.register(selector, SelectionKey.OP_ACCEPT);

        System.out.println("服务器启动...");

        while (true) {

            /**
             * 3.select();
             * 等待就绪事件，Linux环境中内核调用epoll_wait
             * 内核检查就绪链表是否为空
             *  如果非空：直接拷贝链表中的就绪时间到用户空间
             *  如果为空：线程阻塞，直到超时（timeout参数指定的时间）或 有事件就绪（通过回调函数添加fd到就绪链表）
             */
            selector.select();

            /**
             * 4.selectedKeys();处理就绪事件
             * 内核将就绪的fd和事件类型填充到events数组
             * java根据fd找到对应的channel和SelectionKey
             * ⏰处理事件之后，需要手动清楚就绪状态（key.remove()），否则下次select()会重复处理
             */
            Set<SelectionKey> keys = selector.selectedKeys();
            Iterator<SelectionKey> iter = keys.iterator();

            while (iter.hasNext()) {
                SelectionKey key = iter.next();
                iter.remove();

                if (key.isAcceptable()) {
                    registerClient(server, selector);
                } else if (key.isReadable() || key.isWritable()) {
                    handleMessage(key);
                }
            }
        }
    }

    private static void registerClient(ServerSocketChannel server, Selector selector)
        throws IOException {
        SocketChannel client = server.accept();
        client.configureBlocking(false);
        String clientId = "用户" + client.getRemoteAddress();

        // 创建上下文并注册
        ClientContext clientContext = new ClientContext(client, clientId, selector);
        clients.put(clientId, clientContext);
        client.register(selector, SelectionKey.OP_READ, clientContext);

        // 发送欢迎消息
        System.out.println(clientId + " 已连接");
        sendMessage(clientContext, "欢迎加入聊天室！你的ID: " + clientId);
    }

    private static void handleMessage(SelectionKey key) throws IOException {
        ClientContext context = (ClientContext) key.attachment();

        if (key.isReadable()) {
            SocketChannel client = context.channel;
            ByteBuffer buffer = ByteBuffer.allocate(256);

            try {
                int read = client.read(buffer);
                if (read == -1) {
                    disconnectClient(context);
                    return;
                }

                buffer.flip();
                String message = StandardCharsets.UTF_8.decode(buffer).toString();

                // 私聊格式: @目标用户 消息内容
                if (message.startsWith("@")) {
                    int spaceIdx = message.indexOf(' ');
                    if (spaceIdx > 0) {
                        String target = message.substring(1, spaceIdx);
                        String privateMsg = message.substring(spaceIdx + 1);
                        sendPrivateMessage(context, target, privateMsg);
                    }
                } else {
                    broadcastMessage(context, message);
                }
            } catch (IOException e) {
                disconnectClient(context);
            }
        }
        else if (key.isWritable()) {
            writeToChannel(context, key);
        }
    }


    private static void sendPrivateMessage(ClientContext senderContext,
                                           String target,
                                           String message) throws IOException {
        ClientContext receiverContext = clients.get(target);
        if (receiverContext != null) {
            String formattedMsg = "[私信]" + senderContext.clientId + ": " + message;
            sendMessage(receiverContext, formattedMsg);
            sendMessage(senderContext, "[系统]私信已发送至" + target);
        } else {
            sendMessage(senderContext, "[系统]用户不存在: " + target);
        }
    }


    private static void broadcastMessage(ClientContext senderContext, String message)
            throws IOException {
        String formattedMsg = senderContext.clientId + ": " + message;

        for (ClientContext context : clients.values()) {
            if (context != senderContext) {
                sendMessage(context, formattedMsg);
            }
        }
    }


    private static void sendMessage(ClientContext context, String message)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.wrap(message.getBytes(StandardCharsets.UTF_8));
        /**
         * 直接尝试写入
         * 如果成功写入数据（返回值write > 0），表明发送缓冲区有空间，可继续直接写入
         * 如果.write()方法返回 0 或 抛出 EAGAIN，则必须注册OP_WRITE
         *
         *⏰不可盲目注册OP_WRITE
         *      channel.register(selector, SelectionKey.OP_WRITE);
         *          的后果：OP_WRITE在缓冲区未满时几乎总是就绪状态，使得select()立即返回，导致CPU空转
         * 不可忽略EAGAIN
         *        while (buffer.hasRemaining()) {
         *             channel.write(buffer); // 非阻塞模式下可能死循环
         *         }
         *        在缓冲区满时，write()会立即返回0，导致 忙等待。
         */

        synchronized (context.writeQueue) {
            context.writeQueue.add(buffer);
        }
        // 从非事件线程调用，需要主动触发写操作
        writeToChannel(context, null);
    }

    private static void writeToChannel(ClientContext context, SelectionKey key)
            throws IOException {
        SocketChannel channel = context.channel;
        Selector selector = context.selector;  // 从上下文中获取Selector

        // 获取当前缓冲区或从队列取新数据
        if (context.currentBuffer == null) {
            synchronized (context.writeQueue) {
                context.currentBuffer = context.writeQueue.poll();
            }
        }

        // 循环处理写操作
        while (context.currentBuffer != null) {
            int written = channel.write(context.currentBuffer);
            if (written == -1) {
                disconnectClient(context);
                return;
            }

            if (context.currentBuffer.hasRemaining()) {
                // 部分写入，注册OP_WRITE
                SelectionKey clientKey = (key != null) ? key : channel.keyFor(selector);
                if (clientKey != null && clientKey.isValid()) {
                    int newOps = clientKey.interestOps() | SelectionKey.OP_WRITE;
                    clientKey.interestOps(newOps);
                }
                return;
            } else {
                // 当前缓冲区写完，取下一个
                synchronized (context.writeQueue) {
                    context.currentBuffer = context.writeQueue.poll();
                }
            }
        }

        // 所有数据写完，取消OP_WRITE
        SelectionKey clientKey = (key != null) ? key : channel.keyFor(selector);
        if (clientKey != null && clientKey.isValid()) {
            int newOps = clientKey.interestOps() & ~SelectionKey.OP_WRITE;
            clientKey.interestOps(newOps);
        }
    }

    private static void disconnectClient(ClientContext context) throws IOException {
        if (context != null) {
            clients.remove(context.clientId);
            System.out.println(context.clientId + " 断开连接");

            // 取消关联的SelectionKey
            SelectionKey key = context.channel.keyFor(context.selector);
            if (key != null) key.cancel();

            context.channel.close();
        }
    }


//    private static void disconnectClient(SocketChannel client) throws IOException {
//        String clientId = getClientId(client);
//        clients.remove(clientId);
//        System.out.println(clientId + " 断开连接");
//        client.close();
//    }
//
//    private static String getClientId(SocketChannel client) {
//        return "用户" + client.socket().getRemoteSocketAddress();
//    }
}
