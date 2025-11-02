package com.aniltonmoraisjr;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class MenuItemsServer {

  public static void main(String[] args) throws IOException {
    // Config a port in localhost:8000
    final InetSocketAddress inetSocketAddress = new InetSocketAddress(8000);
    // Create a server
    HttpServer server = HttpServer.create(inetSocketAddress, 0);

    // Create a context to the server created above
    server.createContext("/menuItems.json", exchange -> {
      // Get json file in the path and read the content transforming it in string
      final Path path = Path.of("menuItems.json");
      final String json = Files.readString(path);
      final byte[] bytes = json.getBytes(); // Transform in bytes

      // Set headers
      final Headers responseHeaders = exchange.getResponseHeaders();
      responseHeaders.set("Content-Type", "application/json");

      exchange.sendResponseHeaders(200, bytes.length);

      // Write the response body
      final OutputStream responseBody = exchange.getResponseBody();
      responseBody.write(bytes);
    });

    System.out.println("Server running on port: " + server.getAddress().getPort());

    server.start();
  }
}
