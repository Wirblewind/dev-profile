package com.example.backend.user;

import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createOrUpdateFromGithub(OAuth2User oAuth2User, String githubAccessToken) {
        Map<String, Object> attributes = oAuth2User.getAttributes();
        long githubId = ((Number) attributes.get("id")).longValue();

        User user = userRepository
                .findByGithubId(githubId)
                .orElseGet(User::new);

        user.setGithubId(githubId);
        user.setLogin((String) attributes.get("login"));
        user.setAvatarUrl((String) attributes.get("avatar_url"));
        user.setGithubAccessToken(githubAccessToken);
        user.setName((String) attributes.get("name"));
        user.setCompany((String) attributes.get("company"));
        user.setLocation((String) attributes.get("location"));
        user.setBio((String) attributes.get("bio"));
        user.setBlog((String) attributes.get("blog"));
        user.setEmail((String) attributes.get("email"));
        user.setLastSyncedAt(Instant.now());
        String createdAt = (String) attributes.get("created_at");
        String updatedAt = (String) attributes.get("updated_at");

        if (createdAt != null) {
            user.setGithubCreatedAt(Instant.parse(createdAt));
        }
        if (updatedAt != null) {
            user.setGithubUpdatedAt(Instant.parse(updatedAt));
        }

        return userRepository.save(user);
    }

    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow();
    }
}
