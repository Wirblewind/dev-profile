package com.example.backend.dashboard;

import com.example.backend.repository.Repository;
import com.example.backend.repository.RepositoryRepository;
import com.example.backend.user.User;
import com.example.backend.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class DashboardIntegrationTest {

    @Container
    @ServiceConnection
    private static PostgreSQLContainer postgreSQLContainer = new PostgreSQLContainer("postgres:16");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RepositoryRepository repositoryRepository;

    @BeforeEach
    public void cleanDatabase() {
        repositoryRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void shouldReturnDashboardForAuthenticatedUser() throws Exception {
        // Arrange
        User testUser = new User();
        // SetId is GEneratedValue
        testUser.setGithubId(12345L);
        testUser.setLogin("test-user");
        testUser.setName("Test User");

        testUser = userRepository.save(testUser);

        Repository repository1 = createRepository(
                1001L,
                testUser,
                "backend",
                "Java",
                10,
                3,
                Instant.parse("2026-08-08T10:00:00Z")
        );

        Repository repository2 = createRepository(
                1002L,
                testUser,
                "frontend",
                "Typescript",
                5,
                2,
                Instant.parse("2026-08-09T10:00:00Z")
        );

        Repository repository3 = createRepository(
                1003L,
                testUser,
                "api",
                "Java",
                20,
                4,
                Instant.parse("2026-08-07T10:00:00Z")
        );

        repositoryRepository.saveAll(List.of(repository1, repository2, repository3));

        UUID userId = testUser.getId();

        // Act n Assert
        mockMvc.perform(get("/users/me/dashboard").with(jwt().jwt(jwt -> jwt.subject(userId.toString()))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.repositoryCount").value(3))
                .andExpect(jsonPath("$.totalStars").value(35))
                .andExpect(jsonPath("$.totalForks").value(9))
                .andExpect(jsonPath("$.topLanguages[0].language").value("Java"))
                .andExpect(jsonPath("$.topLanguages[0].repositoryCount").value(2))
                .andExpect(jsonPath("$.recentRepositories[0].name").value("frontend"));
    }

    private Repository createRepository(
            Long githubId,
            User owner,
            String name,
            String primaryLanguage,
            int stars,
            int forks,
            Instant updatedAt
    ) {
        Repository repository = new Repository();
        repository.setGithubId(githubId);
        repository.setOwner(owner);
        repository.setName(name);
        repository.setFullName("test-user/" + name);
        repository.setHtmlUrl("https://github.com/test-user/" + name);
        repository.setPrimaryLanguage(primaryLanguage);
        repository.setStars(stars);
        repository.setForks(forks);
        repository.setFork(false);
        repository.setPrivateRepository(false);
        repository.setArchived(false);
        repository.setGithubUpdatedAt(updatedAt);
        repository.setLastSyncedAt(Instant.parse("2026-08-09T10:00:00Z"));

        return repository;
    }
}
