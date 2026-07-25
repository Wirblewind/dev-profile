package com.example.backend.user;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setLogin(user.getLogin());
        response.setAvatarUrl(user.getAvatarUrl());
        response.setName(user.getName());
        response.setCompany(user.getCompany());
        response.setLocation(user.getLocation());
        response.setBio(user.getBio());

        return response;
    }
}
