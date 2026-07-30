package com.example.backend.sync;

import java.time.Instant;

public record RepositorySyncResult(
        int fetchedRepositories,
        int createdRepositories,
        int updatedRepositories,
        Instant synchronizedAt
) {
}
