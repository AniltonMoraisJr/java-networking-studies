package com.aniltonmoraisjr;

import java.net.URL;
import java.util.Scanner;

public class ClientViaCepWithURL {

  public static void main(String[] args) throws Exception {
    String baseUrl = "https://viacep.com.br/ws/01001000/json/";
    URL url = new URL(baseUrl);

    try(Scanner scanner = new Scanner(url.openStream())){
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        System.out.println(line);
      }
    }catch (Exception e){
      e.printStackTrace();
    }
  }
}
