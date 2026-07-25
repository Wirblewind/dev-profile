package com.example.backend.auth;


import com.example.backend.config.AppProperties;
import com.example.backend.user.User;
import com.example.backend.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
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

    public OAuth2AuthenticationSuccessHandler(JwtEncoder jwtEncoder, UserService userService, JwtService jwtService, AuthCookieService authCookieService, AppProperties appProperties) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authCookieService = authCookieService;
        this.appProperties = appProperties;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = token.getPrincipal();
        User user = userService.createOrUpdateFromGithub(oAuth2User);

        String jwt = this.jwtService.createToken(user.getId());
        this.authCookieService.addAuthenticationCookie(response, jwt);

        response.sendRedirect(appProperties.getFrontendUrl());
    }
}
