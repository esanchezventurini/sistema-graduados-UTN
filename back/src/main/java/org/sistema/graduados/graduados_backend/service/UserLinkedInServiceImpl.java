package org.sistema.graduados.graduados_backend.service;

import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class UserLinkedInServiceImpl {
    private static final String LINKEDIN_ACCESS_TOKEN_URL = "https://www.linkedin.com/oauth/v2/accessToken";
    private static final String LINKEDIN_USER_PROFILE_URL = "https://api.linkedin.com/v2/me?projection=(id,firstName,lastName)";

    public static void hacerCosas(String code) throws IOException {
        String redirectUri = "http://localhost:3000/login";
        String clientId = "";
        String clientSecret = "";

        String accessToken = getAccessToken(code, redirectUri, clientId, clientSecret);
        String userProfile = getUserProfile(accessToken);

        System.out.println("Access Token: " + accessToken);
        System.out.println("User Profile: " + userProfile);
    }

    public static String getAccessToken(String code, String redirectUri, String clientId, String clientSecret) {
        String grantType = "authorization_code";

        try {
            String url = String.format(
                    "https://www.linkedin.com/oauth/v2/accessToken?grant_type=%s&code=%s&redirect_uri=%s&client_id=%s&client_secret=%s",
                    URLEncoder.encode(grantType, StandardCharsets.UTF_8),
                    URLEncoder.encode(code, StandardCharsets.UTF_8),
                    URLEncoder.encode(redirectUri, StandardCharsets.UTF_8),
                    URLEncoder.encode(clientId, StandardCharsets.UTF_8),
                    URLEncoder.encode(clientSecret, StandardCharsets.UTF_8)
            );

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(" "))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
                return jsonObject.get("access_token").getAsString();
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static String getUserProfile(String accessToken) {
        try {
            String url = "https://api.linkedin.com/v2/me?projection=(id,firstName,lastName)";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + accessToken)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
                String userId = jsonObject.get("id").getAsString();
                String firstName = jsonObject.getAsJsonObject("firstName").get("localized").getAsJsonObject().get("en_US").getAsString();
                String lastName = jsonObject.getAsJsonObject("lastName").get("localized").getAsJsonObject().get("en_US").getAsString();
                System.out.println("User ID: " + userId);
                System.out.println("First Name: " + firstName);
                System.out.println("Last Name: " + lastName);
            } else {
                System.out.println("Error: " + response.statusCode() + " " + response.body());
            }

            return response.body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}
