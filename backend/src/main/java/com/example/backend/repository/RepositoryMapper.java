package com.example.backend.repository;

import org.springframework.stereotype.Component;

@Component
public class RepositoryMapper {

    public RepositoryResponse toResponse(Repository repository) {
        return new RepositoryResponse(
                repository.getId(),
                repository.getGithubId(),
                repository.getName(),
                repository.getFullName(),
                repository.getDescription(),
                repository.getHtmlUrl(),
                repository.getPrimaryLanguage(),
                repository.getStars(),
                repository.getForks(),
                repository.isFork(),
                repository.isPrivateRepository(),
                repository.isArchived(),
                repository.getGithubCreatedAt(),
                repository.getGithubUpdatedAt(),
                repository.getGithubPushedAt(),
                repository.getLastSyncedAt()
        );
    }
}
