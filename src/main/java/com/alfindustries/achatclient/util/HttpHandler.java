package com.alfindustries.achatclient.util;

import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpHandler {
    private static final HttpClient httpClient = HttpClient.newHttpClient();

    /**
     * Makes an HTTP GET request
     * @param uri URI to request to
     * @return The HTTP response
     */
    public static String getRequest(String uri) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .GET()
                    .header("Accept", "application/json")
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();
        } catch (Exception e) {
            if (e instanceof ConnectException)
                return "SOCKOPT";
            return "ERROR";
        }
    }
}
