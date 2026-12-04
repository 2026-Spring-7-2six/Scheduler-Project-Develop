package com.example.scheduler.dto;

import java.time.LocalDateTime;

import com.example.scheduler.entity.User;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "name",
    "email",
    "createdAt",
    "updatedAt"
})
public record UserResponseDto(
    Integer id,
    String name,
    String email,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public UserResponseDto(User user) {
        this(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
}
