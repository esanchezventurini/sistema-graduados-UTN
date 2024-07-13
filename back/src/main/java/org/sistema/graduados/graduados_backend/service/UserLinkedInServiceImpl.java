package org.sistema.graduados.graduados_backend.service;

import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.UserLinkedInResponseDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.model.UserLinkedInProfile;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.UserLinkedInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLinkedInServiceImpl implements UserLinkedInService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;

    @Autowired
    public UserLinkedInServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.mapper = new ModelMapper();
    }

    //private static final String LINKEDIN_ACCESS_TOKEN_URL = "https://www.linkedin.com/oauth/v2/accessToken";
    //private static final String LINKEDIN_USER_PROFILE_URL = "https://api.linkedin.com/v2/me?projection=(id,firstName,lastName)";

    public UserLinkedInResponseDTO getLinkedInUser(String code) {
        String redirectUri = "http://localhost:3000/login";
        String clientId = "77nxeh9gubp2mc";
        String clientSecret = "KYMggJEj30qwis23";

        var accessToken = getAccessToken(code, redirectUri, clientId, clientSecret);
        var userProfile = getUserProfile(accessToken);

        if(userProfile == null) {
            return null;
        }

        var user = userRepository.findByUserLinkedinId(userProfile.getUserId());

        var response = new UserLinkedInResponseDTO();

        if(user == null) {
            user = new User(userProfile.getGivenName(),
                    userProfile.getFamilyName(),
                    userProfile.getPicture(),
                    userProfile.getEmail(),
                    userProfile.getUserId());
            user = userRepository.insert(user);
            response.setIsNewUser(true);
        }

        var userResponseDto = mapper.map(user, UserResponseDTO.class);

        response.setUserResponseDTO(userResponseDto);

        return response;
    }

    private String getAccessToken(String code, String redirectUri, String clientId, String clientSecret) {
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

            var client = HttpClient.newHttpClient();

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
            return null;
            //TODO: log error
        }
    }

    private UserLinkedInProfile getUserProfile(String accessToken) {
        try {
            String url = "https://api.linkedin.com/v2/userinfo";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + accessToken)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();

                var user = new UserLinkedInProfile();
                user.setUserId(jsonObject.get("sub").getAsString());
                user.setName(jsonObject.get("name").getAsString());
                user.setGivenName(jsonObject.get("given_name").getAsString());
                user.setFamilyName(jsonObject.get("family_name").getAsString());
                user.setPicture(jsonObject.get("picture").getAsString());
                JsonObject locale = jsonObject.getAsJsonObject("locale");
                user.setLanguage(locale.get("language").getAsString());
                user.setCountry(locale.get("country").getAsString());
                user.setEmail(jsonObject.get("email").getAsString());
                user.setEmailVerified(jsonObject.get("email_verified").getAsBoolean());

                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            //TODO: log error
            return null;
        }
    }
}
