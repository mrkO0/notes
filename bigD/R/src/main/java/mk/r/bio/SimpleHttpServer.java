package mk.r.bio;

import java.net.*;
import java.io.*;
import java.nio.file.*;

public class SimpleHttpServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(8080);
        System.out.println("HTTP Server listening on port 8080");
        
        while (true) {
            try (Socket client = server.accept();
                 BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
                 OutputStream out = client.getOutputStream()) {
                
                // 1. 解析请求
                String requestLine = in.readLine();
                if (requestLine == null) continue;
                
                // 2. 提取请求路径（简单路由）
                String path = extractPath(requestLine);
                
                // 3. 构建响应
                byte[] response = buildResponse(path);
                
                // 4. 发送响应
                out.write(response);
            }
        }
    }

    private static String extractPath(String requestLine) {
        String[] parts = requestLine.split(" ");
        return parts.length > 1 ? parts[1] : "/";
    }

    private static byte[] buildResponse(String path) throws IOException {
        // 默认路由
        if ("/".equals(path)) path = "/index.html";
        
        Path filePath = Paths.get("static" + path);
        if (!Files.exists(filePath)) {
            return ("HTTP/1.1 404 Not Found\r\n\r\n" + 
                    "<h1>404 Not Found</h1>").getBytes();
        }

        // 读取文件内容
        byte[] fileContent = Files.readAllBytes(filePath);
        
        // 根据扩展名确定Content-Type
        String contentType = "text/plain";
        if (path.endsWith(".html")) contentType = "text/html";
        else if (path.endsWith(".css")) contentType = "text/css";
        
        // 构建HTTP响应头
        String header = "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: " + contentType + "\r\n" +
                        "Content-Length: " + fileContent.length + "\r\n" +
                        "Connection: close\r\n\r\n";
        
        // 合并头和内容
        ByteArrayOutputStream response = new ByteArrayOutputStream();
        response.write(header.getBytes());
        response.write(fileContent);
        return response.toByteArray();
    }
}