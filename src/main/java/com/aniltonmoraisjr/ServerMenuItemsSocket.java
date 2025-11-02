package com.aniltonmoraisjr;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerMenuItemsSocket {

  private final static Database database = new Database();

  public static void main(String[] args) throws Exception {
    try(ExecutorService executorService = Executors.newFixedThreadPool(50)) {
      try (final ServerSocket server = new ServerSocket(8000)) {
        System.out.println("Server started");
        while (true) {
          final Socket clientSocket = server.accept();
          executorService.execute(() -> handleRequest(clientSocket));
        }
      }
    }
  }

  private static void handleRequest(Socket clientSocket) {
    try (clientSocket) {
      System.out.println("Client connected");
      final InputStream clientIS = clientSocket.getInputStream();

      StringBuilder sb = new StringBuilder();

      int data;
      do {
        data = clientIS.read();
        sb.append((char) data);
      } while (clientIS.available() > 0);

      final String request = sb.toString();
      System.out.println(request);

      final String[] requestParts = request.split("\r\n\r\n");
      final String requestLineAndHeaders = requestParts[0];
      final String[] parsedRequestParts = requestLineAndHeaders.split("\r\n");
      final String requestLine = parsedRequestParts[0];
      final String[] requestTokens = requestLine.split(" ");

      final String methodHttp = requestTokens[0];
      final String requestURI = requestTokens[1];

      final OutputStream clientOS = clientSocket.getOutputStream();
      final PrintStream clientOut = new PrintStream(clientOS);

      if(methodHttp.equalsIgnoreCase("GET") && requestURI.equalsIgnoreCase("/menuItems")){
        getAllItems(clientOut);
      } else if(methodHttp.equalsIgnoreCase("GET") && requestURI.equalsIgnoreCase("/menuItems/total")){
        getItemsTotal(clientOut);
      } else if(methodHttp.equalsIgnoreCase("POST") && requestURI.equalsIgnoreCase("/menuItems")) {
        if(requestParts.length == 1){
          clientOut.println("HTTP/1.1 400 Bad Request");
          return;
        }
        final String requestBody = requestParts[1];
        Gson gson = new Gson();
        final MenuItem menuItem = gson.fromJson(requestBody, MenuItem.class);

        saveNewMenuItem(menuItem, clientOut);
      } else {
        clientOut.println("HTTP/1.1 404 Not Found");
      }
      Thread.sleep(250);


    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  private static void saveNewMenuItem(MenuItem menuItem, PrintStream clientOut) {

    database.addNewMenuItem(menuItem);
    clientOut.println("HTTP/1.1 201 Created");
    clientOut.println("Content-Type: text/plain; charset=utf-8");
    clientOut.println();
    clientOut.println("Item added successfully");
  }

  private static void getAllItems(PrintStream clientOut) throws IOException {
    final List<MenuItem> menuItems = database.listMenuItems();
    Gson gson = new Gson();
    final String menuItemsJson = gson.toJson(menuItems);

    clientOut.println("HTTP/1.1 200 OK");
    clientOut.println("Content-Type: application/json; charset=utf-8");
    clientOut.println();
    clientOut.println(menuItemsJson);
  }

  private static void getItemsTotal(PrintStream clientOut) throws IOException {
    final List<MenuItem> menuItems = database.listMenuItems();
    final int total = menuItems.size();

    clientOut.println("HTTP/1.1 200 OK");
    clientOut.println("Content-Type: text/plain; charset=utf-8");
    clientOut.println();
    clientOut.println(total);
  }

}
