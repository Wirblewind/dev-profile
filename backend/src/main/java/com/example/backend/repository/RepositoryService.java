package com.example.backend.repository;

import com.example.backend.user.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RepositoryService {

    private final RepositoryRepository repositoryRepository;
    private final RepositoryMapper repositoryMapper;

    public RepositoryService(RepositoryRepository repositoryRepository, RepositoryMapper repositoryMapper) {
        this.repositoryRepository = repositoryRepository;
        this.repositoryMapper = repositoryMapper;
    }

    @Transactional(readOnly = true)
    public List<RepositoryResponse> getRepositoriesForUser(User user) {
        return repositoryRepository
                .findAllByOwnerOrderByGithubUpdatedAtDesc(user)
                .stream()
                .map(this.repositoryMapper::toResponse)
                .toList();
    }
}