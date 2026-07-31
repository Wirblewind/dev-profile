package com.example.backend.dashboard;

import java.util.List;

public record DashboardResponse(
        long repositoryCount,
        long totalStars,
        long totalForks,
        List<LanguageSummary> topLanguages,
        List<RecentRepositorySummary> recentRepositories
) {
}