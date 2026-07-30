package com.example.backend.auth;


import com.example.backend.config.AppProperties;
import com.example.backend.user.User;
import com.example.backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2AuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthCookieService authCookieService;
    private final AppProperties appProperties;
    private final OAuth2AuthorizedClientService authorizedClientService;

    public OAuth2AuthenticationSuccessHandler(UserService userService, JwtService jwtService, AuthCookieService authCookieService, AppProperties appProperties, OAuth2AuthorizedClientService authorizedClientService) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authCookieService = authCookieService;
        this.appProperties = appProperties;
        this.authorizedClientService = authorizedClientService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = token.getPrincipal();

        // Retrieve github access token for further uses.
        OAuth2AuthorizedClient authorizedClient =
                authorizedClientService.loadAuthorizedClient(
                        token.getAuthorizedClientRegistrationId(),
                        token.getName()
                );

        String githubAccessToken =
                authorizedClient.getAccessToken().getTokenValue();

        User user = userService.createOrUpdateFromGithub(oAuth2User, githubAccessToken);

        String jwt = this.jwtService.createToken(user.getId());
        this.authCookieService.addAuthenticationCookie(response, jwt);

        response.sendRedirect(appProperties.getFrontendUrl());
    }
}
