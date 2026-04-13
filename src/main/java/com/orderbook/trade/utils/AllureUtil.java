package com.orderbook.trade.utils;

import io.qameta.allure.Allure;

/**
 * This is utility class for showing results on dashboard UI 
 *  This below code logs request and response information helps to show in 
 *  Test reults UI Dashboard
 */
import io.qameta.allure.Allure;

public class AllureUtil {

    public static void logRequest(String url, String method, String headers, String body) {
        Allure.step("API Request Details");

        Allure.addAttachment("Request URL", url);
        Allure.addAttachment("HTTP Method", method);
        Allure.addAttachment("Headers", headers);
        Allure.addAttachment("Request Body", body);
    }

    public static void logResponse(int statusCode, String responseBody) {
        Allure.step("API Response Details");

        Allure.addAttachment("Status Code", String.valueOf(statusCode));
        Allure.addAttachment("Response Body", responseBody);
    }

    public static void logAuth(String apiKey) {
        Allure.step("Authentication Info");
        Allure.addAttachment("X-API-KEY", apiKey);
    }
}