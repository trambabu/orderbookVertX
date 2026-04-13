package com.orderbook.trade.utils;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiExecutor {

    private static final HttpClient client = HttpClient.newHttpClient();

    public static HttpResponse<String> post(String url, String requestBody, String apiKey) throws Exception {

        // Log Authentication
        AllureUtil.logAuth(apiKey);

        // Log Request
        AllureUtil.logRequest(
                url,
                "POST",
                "Content-Type: application/json\nX-API-KEY: " + apiKey,
                requestBody
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("X-API-KEY", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        // Log Response
        AllureUtil.logResponse(response.statusCode(), response.body());

        return response;
    }
}