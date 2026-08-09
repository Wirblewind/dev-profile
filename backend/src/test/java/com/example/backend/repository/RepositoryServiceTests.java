package com.example.backend.repository;

import com.example.backend.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RepositoryServiceTests {

    @Mock
    private RepositoryRepository repositoryRepository;

    @InjectMocks
    private RepositoryService repositoryService;

    @BeforeEach
    public void setUp() {
        repositoryService = new RepositoryService(
                repositoryRepository,
                new RepositoryMapper()
        );
    }

    // Happy path
    @Test
    public void shouldReturnRepository(){
        // Arrange
        User testUser = new User();
        testUser.setId(UUID.randomUUID());
        testUser.setName("test-user");

        Repository repository = new Repository();
        repository.setId(UUID.randomUUID());
        repository.setName("repo-test");
        repository.setOwner(testUser);

        when(repositoryRepository.findAllByOwnerOrderByGithubUpdatedAtDesc(testUser)).thenReturn(List.of(repository));

        // Act
        List<RepositoryResponse> repoResponse = repositoryService.getRepositoriesForUser(testUser);

        // Assert
        assertEquals(1, repoResponse.size());
        assertEquals("repo-test", repoResponse.get(0).name());
    }

    // Edge case
    @Test
    public void shouldReturnEmptyRepositoryList(){
        // Arrange
        User testUser = new User();
        UUID testUserID = new UUID(8L,8L);
        testUser.setId(testUserID);
        testUser.setName("test-user");

        when(repositoryRepository.findAllByOwnerOrderByGithubUpdatedAtDesc(testUser)).thenReturn(List.of());

        // Act
        List<RepositoryResponse> repoResponse = repositoryService.getRepositoriesForUser(testUser);

        // Assert
        assertTrue(repoResponse.isEmpty());
    }
}
