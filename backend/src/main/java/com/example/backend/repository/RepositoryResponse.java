package com.example.backend.repository;

import java.time.Instant;
import java.util.UUID;

public record RepositoryResponse(
        UUID id,
        Long githubId,
        String name,
        String fullName,
        String description,
        String htmlUrl,
        String primaryLanguage,
        Integer stars,
        Integer forks,
        boolean fork,
        boolean privateRepository,
        boolean archived,
        Instant githubCreatedAt,
        Instant githubUpdatedAt,
        Instant githubPushedAt,
        Instant lastSyncedAt
) {
}