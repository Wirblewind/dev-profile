package com.example.backend.github;

import com.example.backend.user.User;
import org.springframework.stereotype.Service;

@Service
public class GitHubTokenService {

    public String getAccessToken(User user) {
        String accessToken = user.getGithubAccessToken();

        if (accessToken == null || accessToken.isBlank()) {
            throw new MissingGithubAccessTokenException();
        }

        return accessToken;
    }
}