package com.example.backend.dashboard;

import com.example.backend.repository.Repository;
import com.example.backend.repository.RepositoryRepository;
import com.example.backend.user.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DashboardServiceTests {

    @Mock
    private RepositoryRepository repositoryRepository;

    @InjectMocks
    private DashboardService dashboardService;

    private List<Repository> createRepositories(User testUser){
        Repository repo1 = new Repository();
        repo1.setId(UUID.randomUUID());
        repo1.setOwner(testUser);
        repo1.setName("backend");
        repo1.setStars(10);
        repo1.setForks(3);
        repo1.setPrimaryLanguage("Java");
        repo1.setGithubUpdatedAt(
                Instant.parse("2026-08-08T10:00:00Z")
        );

        Repository repo2 = new Repository();
        repo2.setId(UUID.randomUUID());
        repo2.setOwner(testUser);
        repo2.setName("frontend");
        repo2.setStars(5);
        repo2.setForks(2);
        repo2.setPrimaryLanguage("TypeScript");
        repo2.setGithubUpdatedAt(
                Instant.parse("2026-08-09T10:00:00Z")
        );

        Repository repo3 = new Repository();
        repo3.setId(UUID.randomUUID());
        repo3.setOwner(testUser);
        repo3.setName("api");
        repo3.setStars(20);
        repo3.setForks(4);
        repo3.setPrimaryLanguage("Java");
        repo3.setGithubUpdatedAt(
                Instant.parse("2026-08-07T10:00:00Z")
        );

        return List.of(repo1, repo2, repo3);
    }

    @Test
    public void shouldReturnDashboardForUser(){
        // Arrange
        User testUser = new User();
        testUser.setId(UUID.randomUUID());
        testUser.setName("testUser");

        List<Repository> repositories = createRepositories(testUser);

        when(repositoryRepository.findAllByOwner(testUser)).thenReturn(repositories);

        // Act
        DashboardResponse dashboardResponse = dashboardService.getDashboardForUser(testUser);

        // Assert
        assertEquals(3, dashboardResponse.repositoryCount());
        assertEquals(35, dashboardResponse.totalStars());
        assertEquals(9, dashboardResponse.totalForks());

        assertEquals(2, dashboardResponse.topLanguages().size());
        assertEquals("Java", dashboardResponse.topLanguages().get(0).language());
        assertEquals(2, dashboardResponse.topLanguages().get(0).repositoryCount());

        assertEquals(3, dashboardResponse.recentRepositories().size());
        assertEquals(
                "frontend",
                dashboardResponse.recentRepositories().get(0).name()
        );
    }

    @Test
    public void shouldReturnEmptyDashboardWhenUserHasNoRepositories() {
        // Arrange
        User testUser = new User();
        testUser.setId(UUID.randomUUID());
        testUser.setName("testUser");

        when(repositoryRepository.findAllByOwner(testUser)).thenReturn(List.of());

        // Act
        DashboardResponse dashboardResponse = dashboardService.getDashboardForUser(testUser);

        // Assert
        assertEquals(0, dashboardResponse.repositoryCount());
        assertEquals(0, dashboardResponse.totalStars());
        assertEquals(0, dashboardResponse.totalForks());
        assertEquals(0, dashboardResponse.topLanguages().size());
        assertEquals(0, dashboardResponse.recentRepositories().size());
    }

    @Test
    public void shouldHandleNullValuesInRepositories(){
        // Arrange
        User testUser = new User();
        testUser.setId(UUID.randomUUID());
        testUser.setName("testUser");

        Repository repo1 = new Repository();
        repo1.setId(UUID.randomUUID());
        repo1.setOwner(testUser);
        repo1.setName("broken-repo");
        repo1.setStars(null);
        repo1.setForks(null);
        repo1.setPrimaryLanguage(null);
        repo1.setGithubUpdatedAt(null);

        when(repositoryRepository.findAllByOwner(testUser)).thenReturn(List.of(repo1));

        // Act
        DashboardResponse dashboardResponse = dashboardService.getDashboardForUser(testUser);

        // Assert
        assertEquals(1, dashboardResponse.repositoryCount());
        assertEquals(0, dashboardResponse.totalStars());
        assertEquals(0, dashboardResponse.totalForks());
        assertEquals(0, dashboardResponse.topLanguages().size());
        assertEquals(0, dashboardResponse.recentRepositories().size());
    }
}
