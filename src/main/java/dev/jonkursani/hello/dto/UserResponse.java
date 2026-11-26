package dev.jonkursani.hello.dto;

import dev.jonkursani.hello.domain.AppUser;

// pa password: hash-i s'del jashtë
public record UserResponse(String username, String role) {
    // entiteti -> DTO
    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getUsername(), user.getRole());
    }
}
