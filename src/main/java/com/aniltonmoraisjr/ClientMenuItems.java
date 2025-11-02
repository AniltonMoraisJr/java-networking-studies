package com.aniltonmoraisjr;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class ClientMenuItems {

  public static void main(String[] args) {
    String baseUrl = "http://localhost:8000/menuItems.json";

    URI uri = URI.create(baseUrl);
    try (HttpClient httpClient = HttpClient.newHttpClient()){
      final HttpRequest httpRequest = HttpRequest.newBuilder(uri).build();
      final HttpResponse<String> httpResponse = httpClient.send(httpRequest,
          BodyHandlers.ofString());
      final String body = httpResponse.body();
      System.out.println(body);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
