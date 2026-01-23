package mk.r.output;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int SERVER_PORT = 8080;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入用户名: ");
        String username = scanner.nextLine();

        try (Socket socket = new Socket(SERVER_IP, SERVER_PORT)) {
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            
            // 发送用户名
            out.println(username);
            
            // 启动消息接收线程
            new Thread(() -> {
                try {
                    String serverMessage;
                    while ((serverMessage = in.readLine()) != null) {
                        System.out.println(serverMessage);
                    }
                } catch (IOException e) {
                    System.out.println("与服务器的连接已断开");
                }
            }).start();

            // 发送消息循环
            System.out.println("开始聊天 (输入'exit'退出):");
            String userInput;
            while (!"exit".equalsIgnoreCase(userInput = scanner.nextLine())) {
                out.println(userInput);
            }
        } catch (UnknownHostException e) {
            System.err.println("服务器未找到: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("连接错误: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("客户端已退出");
        }
    }
}