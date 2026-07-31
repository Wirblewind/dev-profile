package com.example.backend.dashboard;

import com.example.backend.repository.Repository;
import com.example.backend.repository.RepositoryRepository;
import com.example.backend.user.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final RepositoryRepository repositoryRepository;

    public DashboardService(RepositoryRepository repositoryRepository) {
        this.repositoryRepository = repositoryRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponse getDashboardForUser(User user) {
        List<Repository> repositories = repositoryRepository.findAllByOwner(user);

        long totalStars = repositories.stream()
                .mapToLong(repository -> repository.getStars() != null ? repository.getStars() : 0)
                .sum();

        long totalForks = repositories.stream()
                .mapToLong(repository -> repository.getForks() != null ? repository.getForks() : 0)
                .sum();

        List<LanguageSummary> topLanguages = determineTopLanguages(repositories);
        List<RecentRepositorySummary> recentRepositories = determineRecentRepositories(repositories);

        return new DashboardResponse(
                repositories.size(),
                totalStars,
                totalForks,
                topLanguages,
                recentRepositories
        );
    }

    private List<LanguageSummary> determineTopLanguages(List<Repository> repositories) {
        Map<String, Long> languageCounts = repositories.stream()
                .map(Repository::getPrimaryLanguage)
                .filter(language -> language != null && !language.isBlank())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return languageCounts.entrySet().stream()
                .sorted((first, second) -> {
                    int countComparison = Long.compare(second.getValue(), first.getValue());

                    if (countComparison != 0) {
                        return countComparison;
                    }

                    return first.getKey().compareToIgnoreCase(second.getKey());
                })
                .limit(5)
                .map(entry -> new LanguageSummary(entry.getKey(), entry.getValue()))
                .toList();
    }

    private List<RecentRepositorySummary> determineRecentRepositories(List<Repository> repositories) {
        return repositories.stream()
                .filter(repository -> repository.getGithubUpdatedAt() != null)
                .sorted(Comparator.comparing(Repository::getGithubUpdatedAt).reversed())
                .limit(6)
                .map(this::toRecentRepositorySummary)
                .toList();
    }

    private RecentRepositorySummary toRecentRepositorySummary(Repository repository) {
        return new RecentRepositorySummary(
                repository.getId(),
                repository.getName(),
                repository.getFullName(),
                repository.getHtmlUrl(),
                repository.getPrimaryLanguage(),
                repository.getStars(),
                repository.getForks(),
                repository.getGithubUpdatedAt()
        );
    }
}