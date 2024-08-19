package org.sistema.graduados.graduados_backend.service;

import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Optional;
import java.util.logging.Logger;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.linkedIn.UserLinkedInResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.Users.UserLinkedInProfile;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.UserLinkedInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLinkedInServiceImpl implements UserLinkedInService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final Logger logger;
    private final JwtService jwtService;

    @Autowired
    public UserLinkedInServiceImpl(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.mapper = new ModelMapper();
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
    }

    public UserLinkedInResponseDTO getLinkedInUser(String code) {
        String redirectUri = "http://localhost:3000/activateLinkedinUser";
        String clientId = System.getenv("LINKEDIN_CLIENT_ID");
        String clientSecret = System.getenv("LINKEDIN_CLIENT_SECRET");

        var accessToken = getAccessToken(code, redirectUri, clientId, clientSecret);
        var userProfile = getUserProfile(accessToken);

        if(userProfile == null) {
            return null;
        }

        var user = userRepository.findByUserLinkedInId(userProfile.getUserId());

        var response = new UserLinkedInResponseDTO();

        if(user == null) {
            user = userRepository.findByEmail(userProfile.getEmail()).orElse(null);

            if (user != null) {
                user.setUserLinkedInId(userProfile.getUserId());
                user = userRepository.save(user);
            } else {
                user = new User(
                        userProfile.getGivenName(),
                        userProfile.getFamilyName(),
                        userProfile.getPicture(),
                        userProfile.getEmail(),
                        null,
                        userProfile.getUserId(),
                        null,
                        null,
                        null,
                        null,
                        new ArrayList<>(),
                        new ArrayList<>());
                user.setValidated(true);
                user = userRepository.insert(user);
            }
        }

        response.setIsNewUser(!user.isRegisterComplete());

        String jwtToken = jwtService.generateToken(user);

        var loginResponse = new LoginResponseDTO(jwtToken, jwtService.getExpirationTime(),
                user.getPicture(), user.getFullName(),user.isValidated());

        var userResponseDto = mapper.map(user, UserResponseDTO.class);

        response.setUserResponseDTO(userResponseDto);

        response.setLoginResponseDTO(loginResponse);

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
                logger.log(java.util.logging.Level.SEVERE, "Error getting access token from LinkedIn, status code: " + response.statusCode());
                return null;
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error getting access token from LinkedIn: " + e.getMessage());
            return null;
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

                Optional<JsonElement> optionalSub = Optional.ofNullable(jsonObject.get("sub"));
                optionalSub.ifPresent(sub -> user.setUserId(sub.getAsString()));

                Optional<JsonElement> optionalName = Optional.ofNullable(jsonObject.get("name"));
                optionalName.ifPresent(name -> user.setName(name.getAsString()));

                Optional<JsonElement> optionalGivenName = Optional.ofNullable(jsonObject.get("given_name"));
                optionalGivenName.ifPresent(givenName -> user.setGivenName(givenName.getAsString()));

                Optional<JsonElement> optionalFamilyName = Optional.ofNullable(jsonObject.get("family_name"));
                optionalFamilyName.ifPresent(familyName -> user.setFamilyName(familyName.getAsString()));

                Optional<JsonElement> optionalPicture = Optional.ofNullable(jsonObject.get("picture"));
                optionalPicture.ifPresent(picture -> user.setPicture(picture.getAsString()));

                JsonObject locale = jsonObject.getAsJsonObject("locale");

                Optional<JsonElement> optionalLanguage = Optional.ofNullable(locale.get("language"));
                optionalLanguage.ifPresent(language -> user.setLanguage(language.getAsString()));

                Optional<JsonElement> optionalCountry = Optional.ofNullable(locale.get("country"));
                optionalCountry.ifPresent(country -> user.setCountry(country.getAsString()));

                Optional<JsonElement> optionalEmail = Optional.ofNullable(jsonObject.get("email"));
                optionalEmail.ifPresent(email -> user.setEmail(email.getAsString()));

                Optional<JsonElement> optionalEmailVerified = Optional.of(jsonObject.get("email_verified"));
                optionalEmailVerified.ifPresent(emailVerified -> user.setEmailVerified(emailVerified.getAsBoolean()));

                return user;
            } else {
                logger.log(java.util.logging.Level.SEVERE, "Error getting user profile from LinkedIn, status code: " + response.statusCode());
                return null;
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error getting user profile from LinkedIn: " + e.getMessage());
            return null;
        }
    }
}
