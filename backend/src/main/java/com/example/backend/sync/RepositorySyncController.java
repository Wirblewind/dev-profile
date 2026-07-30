package com.example.backend.sync;

import com.example.backend.user.User;
import com.example.backend.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/users/me")
public class RepositorySyncController {

    private final RepositorySyncService repositorySyncService;
    private final UserService userService;

    public RepositorySyncController(RepositorySyncService repositorySyncService, UserService userService) {
        this.repositorySyncService = repositorySyncService;
        this.userService = userService;
    }

    @PostMapping("/sync")
    public RepositorySyncResult synchronizeRepositories(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = UUID.fromString(jwt.getSubject());
        User user = userService.getById(userId);

        return repositorySyncService.synchronizeRepositories(user);
    }
}