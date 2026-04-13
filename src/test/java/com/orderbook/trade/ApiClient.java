package com.orderbook.trade;

import io.qameta.allure.Allure;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    private final HttpClient client = HttpClient.newHttpClient();

    public HttpResponse<String> send(HttpRequest request) throws Exception {

        String method = request.method();
        String url = request.uri().toString();

        Allure.addAttachment("Request Method", method);
        Allure.addAttachment("Request URL", url);

        request.headers().firstValue("Authorization")
                .ifPresent(token -> Allure.addAttachment("Authorization", token));

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Allure.addAttachment("Status Code", String.valueOf(response.statusCode()));
        Allure.addAttachment("Response Body", response.body());

        return response;
    }
}