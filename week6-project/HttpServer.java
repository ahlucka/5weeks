import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class HttpServer {
    public static void main(String[] args) {
        int port = 8080;
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port" + port);

            while (true) {
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("New client connected!");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    String requestLine = reader.readLine();

                    if (requestLine == null || requestLine.isEmpty()) {
                        continue;
                    }

                    System.out.println("Received: " + requestLine);

                    String[] parts = requestLine.split(" ");
                    String method = parts[0];
                    String path = parts[1];
                    
                    if (method == "GET") {
                        String html = "<!DOCTYPE html>\n" +
                                "<html>\n" +
                                "<head>\n" +
                                "    <title>My Simple HTTP Server</title>\n" +
                                "</head>\n" +
                                "<body>\n" +
                                "    <h1>Hello, World!</h1>\n" +
                                "    <p>This is a simple HTTP server.</p>\n" +
                                "</body>\n" +
                                "</html>";
                    }

                    

                } catch (IOException e) {
                    System.err.println("Error handling client: " + e.getMessage());
                }
            }       
        } catch (IOException e) {
            System.err.println("Could not listen on port " + port + ": " + e.getMessage());
        }
    }
}