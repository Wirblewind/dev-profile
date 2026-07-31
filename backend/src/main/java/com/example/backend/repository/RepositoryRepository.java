package com.example.backend.repository;

import com.example.backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RepositoryRepository extends JpaRepository<Repository, UUID> {
    Optional<Repository> findByGithubIdAndOwner(Long githubId, User owner);
    List<Repository> findAllByOwnerOrderByGithubUpdatedAtDesc(User owner);
    List<Repository> findAllByOwner(User owner);
}
