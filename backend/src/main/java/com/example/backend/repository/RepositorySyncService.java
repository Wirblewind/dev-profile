package com.example.backend.repository;

import com.example.backend.github.GitHubClient;
import com.example.backend.github.GitHubRepositoryResponse;
import com.example.backend.user.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class RepositorySyncService {

    private final GitHubClient gitHubClient;
    private final RepositoryRepository repositoryRepository;

    public RepositorySyncService(GitHubClient gitHubClient, RepositoryRepository repositoryRepository) {
        this.gitHubClient = gitHubClient;
        this.repositoryRepository = repositoryRepository;
    }

    public void synchronizeRepositories(User user, String accessToken) {

        List<GitHubRepositoryResponse> githubRepositories =
                gitHubClient.getRepositories(accessToken);

        for (GitHubRepositoryResponse githubRepository : githubRepositories) {

            Repository repository =
                    repositoryRepository
                            .findByGithubId(githubRepository.id())
                            .orElseGet(Repository::new);

            repository.setGithubId(githubRepository.id());
            repository.setOwner(user);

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

            repository.setLastSyncedAt(Instant.now());

            repositoryRepository.save(repository);
        }
    }
}

