package mk.r.nio;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class NioFileServer {
    private static final Map<SocketChannel, FileTransfer> transfers = new ConcurrentHashMap<>();
    
    public static void main(String[] args) throws IOException {
        ServerSocketChannel server = ServerSocketChannel.open();
        server.bind(new InetSocketAddress(8081));
        server.configureBlocking(false);
        
        Selector selector = Selector.open();
        server.register(selector, SelectionKey.OP_ACCEPT);
        
        System.out.println("文件服务器启动...");
        
        while (true) {
            selector.select();
            Set<SelectionKey> keys = selector.selectedKeys();
            
            for (SelectionKey key : keys) {
                if (key.isAcceptable()) {
                    acceptConnection(server, selector);
                } else if (key.isReadable()) {
                    handleTransfer(key);
                }
            }
            keys.clear();
        }
    }
    
    private static void acceptConnection(ServerSocketChannel server, Selector selector)
        throws IOException {
        SocketChannel client = server.accept();
        client.configureBlocking(false);
        client.register(selector, SelectionKey.OP_READ);
        transfers.put(client, new FileTransfer());
    }
    
    private static void handleTransfer(SelectionKey key) throws IOException {
        SocketChannel client = (SocketChannel) key.channel();
        FileTransfer transfer = transfers.get(client);
        ByteBuffer buffer = ByteBuffer.allocate(4096);
        
        int read = client.read(buffer);
        if (read == -1) {
            transfer.close();
            transfers.remove(client);
            client.close();
            return;
        }
        
        buffer.flip();
        
        // 处理文件传输协议
        if (transfer.state == FileTransfer.State.INIT) {
            // 格式: 文件名:文件大小:起始位置
            String header = StandardCharsets.UTF_8.decode(buffer).toString();
            String[] parts = header.split(":");
            transfer.startTransfer(parts[0], Long.parseLong(parts[1]), 
                Long.parseLong(parts[2]));
            sendAck(client, "READY");
        } 
        else if (transfer.state == FileTransfer.State.TRANSFERRING) {
            transfer.write(buffer);
            sendAck(client, "RECEIVED:" + transfer.bytesReceived);
        }
    }
    
    private static void sendAck(SocketChannel client, String ack) 
        throws IOException {
        ByteBuffer buffer = ByteBuffer.wrap(ack.getBytes(StandardCharsets.UTF_8));
        client.write(buffer);
    }
    
    static class FileTransfer {
        enum State { INIT, TRANSFERRING, COMPLETE }
        
        State state = State.INIT;
        FileChannel fileChannel;
        String fileName;
        long fileSize;
        long bytesReceived;
        
        void startTransfer(String fileName, long fileSize, long startPosition) 
            throws IOException {
            this.fileName = fileName;
            this.fileSize = fileSize;
            this.bytesReceived = startPosition;
            
            // 创建文件通道 (支持断点续传)
            RandomAccessFile file = new RandomAccessFile(fileName, "rw");
            fileChannel = file.getChannel();
            fileChannel.position(startPosition);
            
            state = State.TRANSFERRING;
            System.out.println("开始传输: " + fileName + " 从位置: " + startPosition);
        }
        
        void write(ByteBuffer buffer) throws IOException {
            int bytes = fileChannel.write(buffer);
            bytesReceived += bytes;
            
            if (bytesReceived >= fileSize) {
                completeTransfer();
            }
        }
        
        void completeTransfer() throws IOException {
            state = State.COMPLETE;
            fileChannel.close();
            System.out.println("文件传输完成: " + fileName);
        }
        
        void close() throws IOException {
            if (fileChannel != null && fileChannel.isOpen()) {
                fileChannel.close();
            }
        }
    }
}
