package mk.r.bio;


import java.net.ServerSocket;
import java.net.Socket;

public class ThreadLimitDemo {
    public static void main(String[] args) throws Exception {
        final int MAX_THREADS = 3;
        ServerSocket server = new ServerSocket(8080);
        System.out.println("服务器启动，最多处理" + MAX_THREADS + "个连接");

        for (int i = 1; i <= MAX_THREADS; i++) {
            System.out.println("等待第" + i + "个连接...");
            Socket client = server.accept();
            System.out.println("客户端" + i + "连接成功");

            new Thread(() -> {
                try {
                    System.out.println("线程" + Thread.currentThread().getName() + "开始处理");
                    Thread.sleep(10000); // 模拟10秒处理时间
                    client.close();
                    System.out.println("线程" + Thread.currentThread().getName() + "处理完成");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }

        System.out.println("已达到最大线程数，后续连接将被阻塞");
        Socket extraClient = server.accept(); // 这个调用会被阻塞
        System.out.println("这个消息永远不会打印");
    }
}
