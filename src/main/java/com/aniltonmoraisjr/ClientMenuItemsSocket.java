package com.aniltonmoraisjr;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientMenuItemsSocket {

  public static void main(String[] args) throws Exception {
    try(final Socket socket = new Socket("localhost", 8000)) {
      final OutputStream clientOS = socket.getOutputStream();
      final PrintStream clientOut = new PrintStream(clientOS);

      clientOut.println("GET /menuItems HTTP/1.1");
      clientOut.println();

      final InputStream clientIS = socket.getInputStream();
      final Scanner scanner = new Scanner(clientIS);
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        System.out.println(line);
      }
    }
  }
}
