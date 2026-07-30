package com.example.backend.github;

public class MissingGithubAccessTokenException extends RuntimeException {

    public MissingGithubAccessTokenException() {
        super("No GitHub access token is stored for the current user");
    }
}
