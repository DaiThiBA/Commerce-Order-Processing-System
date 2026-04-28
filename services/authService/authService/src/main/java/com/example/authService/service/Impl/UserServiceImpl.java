package com.example.authService.service.Impl;

import com.example.authService.dto.LoginResponse;
import com.example.authService.dto.UserLoginDto;
import com.example.authService.dto.UserRegistrationDto;
import com.example.authService.service.UserService;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.AccessToken;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final Keycloak keyCloak;

    @Value("${keycloak.auth-server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    @Value("${keycloak.credentials.secret}")
    private String clientSecret;

    @Override
    public void createUser(UserRegistrationDto dto) {
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername(dto.getUsername());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setTemporary(false);
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(dto.getPassword());
        user.setCredentials(Collections.singletonList(credential));

        UsersResource usersResource = keyCloak.realm(realm).users();
        Response response = usersResource.create(user);

        if(response.getStatus() != 201){
            log.error("Error creating user, status: {}", response.getStatusInfo().getReasonPhrase());
            throw new RuntimeException("Failed to create user in Keycloak");
        }
        log.info("User created successfully in Keycloak with username: {}", dto.getUsername());
    }

    @Override
    public LoginResponse login(UserLoginDto dto) {
        try(Keycloak keycloakClient = Keycloak.getInstance(
                serverUrl, realm, dto.getUsername(), dto.getPassword(), clientId, clientSecret)){
            AccessTokenResponse accessTokenResponse = keycloakClient.tokenManager().getAccessToken();
            return LoginResponse.builder()
                    .accessToken(accessTokenResponse.getToken())
                    .refreshToken(accessTokenResponse.getRefreshToken())
                    .build();
        } catch (NotAuthorizedException e){
            throw new RuntimeException("Invalid credentials", e);
        }
    }
}
