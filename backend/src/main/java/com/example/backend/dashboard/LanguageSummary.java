package com.example.backend.dashboard;

public record LanguageSummary(
        String language,
        long repositoryCount
) {
}