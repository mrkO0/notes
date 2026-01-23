package mk.r.output;

import java.net.*;
import java.io.*;
import java.util.*;

public class ChatServer {
    private static final int PORT = 8080;
    private static Set<ClientHandler> clients = new HashSet<>();

    public static void main(String[] args) {
        System.out.println("聊天服务器启动中...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("服务器已启动，监听端口: " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("新客户端连接: " + clientSocket);

                ClientHandler clientThread = new ClientHandler(clientSocket);
                clients.add(clientThread);
                clientThread.start();
            }
        } catch (IOException e) {
            System.err.println("服务器异常: " + e.getMessage());
        }
    }

    // 广播消息给所有客户端
    public static void broadcast(String message, ClientHandler excludeClient) {
        for (ClientHandler client : clients) {
            if (client != excludeClient) {
                client.sendMessage(message);
            }
        }
    }

    // 移除断开连接的客户端
    public static void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("客户端断开连接，当前在线: " + clients.size());
    }

    // 客户端处理线程
    static class ClientHandler extends Thread {
        private Socket socket;
        private PrintWriter out;
        private String username;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(
                        socket.getOutputStream(), true);

                // 获取用户名
                username = in.readLine();
                broadcast(username + " 加入了聊天室", this);

                String clientMessage;
                while ((clientMessage = in.readLine()) != null) {
                    System.out.println(username + ": " + clientMessage);
                    broadcast("[" + username + "]: " + clientMessage, this);
                }
            } catch (IOException e) {
                System.out.println(username + " 的连接已断开");
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                removeClient(this);
                broadcast(username + " 离开了聊天室", this);
            }
        }

        // 发送消息给当前客户端
        void sendMessage(String message) {
            out.println(message);
        }
    }
}