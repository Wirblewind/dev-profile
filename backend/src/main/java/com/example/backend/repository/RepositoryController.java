package com.example.backend.repository;

import com.example.backend.user.User;
import com.example.backend.user.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users/me/repositories")
public class RepositoryController {

    private final RepositoryService repositoryService;
    private final UserService userService;

    public RepositoryController(RepositoryService repositoryService, UserService userService) {
        this.repositoryService = repositoryService;
        this.userService = userService;
    }

    @GetMapping
    public List<RepositoryResponse> getRepositories(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = UUID.fromString(jwt.getSubject());
        User user = userService.getById(userId);

        return repositoryService.getRepositoriesForUser(user);
    }
}