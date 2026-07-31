package com.example.backend.sync;

import com.example.backend.github.GitHubClient;
import com.example.backend.github.GitHubRepositoryResponse;
import com.example.backend.github.GitHubTokenService;
import com.example.backend.repository.Repository;
import com.example.backend.repository.RepositoryRepository;
import com.example.backend.user.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class RepositorySyncService {

    private final GitHubClient gitHubClient;
    private final RepositoryRepository repositoryRepository;
    private final GitHubTokenService gitHubTokenService;

    public RepositorySyncService(GitHubClient gitHubClient, RepositoryRepository repositoryRepository, GitHubTokenService gitHubTokenService) {
        this.gitHubClient = gitHubClient;
        this.repositoryRepository = repositoryRepository;
        this.gitHubTokenService = gitHubTokenService;
    }

    public RepositorySyncResult synchronizeRepositories(User user) {
        String accessToken = this.gitHubTokenService.getAccessToken(user);

        List<GitHubRepositoryResponse> githubRepositories =
                gitHubClient.getRepositories(accessToken);

        List<Repository> repositoriesToSave = new ArrayList<>();

        int createdRepositories = 0;
        int updatedRepositories = 0;
        Instant synchronizedAt = Instant.now();

        for (GitHubRepositoryResponse githubRepository : githubRepositories) {
            Optional<Repository> existingRepository =
                    repositoryRepository.findByGithubIdAndOwner(githubRepository.id(), user);

            Repository repository;

            if (existingRepository.isPresent()) {
                repository = existingRepository.get();

                if (hasRepositoryChanged(repository, githubRepository)) {
                    updatedRepositories++;
                }
            } else {
                repository = new Repository();
                repository.setGithubId(githubRepository.id());
                repository.setOwner(user);
                createdRepositories++;
            }

            this.updateRepository(repository, githubRepository, synchronizedAt);

            repositoriesToSave.add(repository);
        }

        repositoryRepository.saveAll(repositoriesToSave);

        return new RepositorySyncResult(
                githubRepositories.size(),
                createdRepositories,
                updatedRepositories,
                synchronizedAt
        );
    }

    private void updateRepository(Repository repository, GitHubRepositoryResponse githubRepository, Instant synchronizedAt) {
        repository.setName(githubRepository.name());
        repository.setFullName(githubRepository.fullName());
        repository.setDescription(githubRepository.description());
        repository.setHtmlUrl(githubRepository.htmlUrl());
        repository.setPrimaryLanguage(githubRepository.language());
        repository.setStars(githubRepository.stars());
        repository.setForks(githubRepository.forks());
        repository.setFork(githubRepository.fork());
        repository.setPrivateRepository(githubRepository.privateRepository());
        repository.setArchived(githubRepository.archived());
        repository.setGithubCreatedAt(githubRepository.createdAt());
        repository.setGithubUpdatedAt(githubRepository.updatedAt());
        repository.setGithubPushedAt(githubRepository.pushedAt());
        repository.setLastSyncedAt(synchronizedAt);
    }

    private boolean hasRepositoryChanged(Repository repository, GitHubRepositoryResponse githubRepository) {
        return !Objects.equals(repository.getName(), githubRepository.name())
                || !Objects.equals(repository.getFullName(), githubRepository.fullName())
                || !Objects.equals(repository.getDescription(), githubRepository.description())
                || !Objects.equals(repository.getHtmlUrl(), githubRepository.htmlUrl())
                || !Objects.equals(repository.getPrimaryLanguage(), githubRepository.language())
                || !Objects.equals(repository.getStars(), githubRepository.stars())
                || !Objects.equals(repository.getForks(), githubRepository.forks())
                || repository.isFork() != githubRepository.fork()
                || repository.isPrivateRepository() != githubRepository.privateRepository()
                || repository.isArchived() != githubRepository.archived()
                || !Objects.equals(repository.getGithubCreatedAt(), githubRepository.createdAt())
                || !Objects.equals(repository.getGithubUpdatedAt(), githubRepository.updatedAt())
                || !Objects.equals(repository.getGithubPushedAt(), githubRepository.pushedAt());
    }
}

