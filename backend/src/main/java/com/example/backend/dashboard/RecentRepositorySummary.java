package com.example.backend.dashboard;

import java.time.Instant;
import java.util.UUID;

public record RecentRepositorySummary(
        UUID id,
        String name,
        String fullName,
        String htmlUrl,
        String primaryLanguage,
        Integer stars,
        Integer forks,
        Instant githubUpdatedAt
) {
}