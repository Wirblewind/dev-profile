package com.example.backend.github;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record GitHubRepositoryResponse(
        Long id,
        String name,

        @JsonProperty("full_name")
        String fullName,

        String description,

        @JsonProperty("html_url")
        String htmlUrl,

        String language,

        @JsonProperty("stargazers_count")
        Integer stars,

        @JsonProperty("forks_count")
        Integer forks,

        boolean fork,

        @JsonProperty("private")
        boolean privateRepository,

        boolean archived,

        @JsonProperty("created_at")
        Instant createdAt,

        @JsonProperty("updated_at")
        Instant updatedAt,

        @JsonProperty("pushed_at")
        Instant pushedAt
) {
}