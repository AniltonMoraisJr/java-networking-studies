package com.aniltonmoraisjr;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class ClientViaCepWithURI {

  public static void main(String[] args) throws Exception {
    String baseUrl = "https://viacep.com.br/ws/01001000/json/";
//    URL url = new URL(baseUrl);
    URI uri = URI.create(baseUrl);

    // Using try-catch-resource
    // Creates a new instance of HttpClient
    try(HttpClient httpClient = HttpClient.newHttpClient()) {
      final HttpRequest httpRequest = HttpRequest.newBuilder(uri).build();
      final HttpResponse<String> httpResponse = httpClient.send(httpRequest, BodyHandlers.ofString());

      final int statusCode = httpResponse.statusCode();
      final String body = httpResponse.body();

      System.out.println(statusCode);
      System.out.println(body);

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
