package com.example.scheduler.dto;

import com.example.scheduler.entity.User;

import jakarta.validation.constraints.*;

public record UserCreateRequestDto(
    String name,
    String email,
    @Size(min = 8)
    String password
) {
    public User toEntity( ) {
        return new User(this.name, this.email, this.password);
    }
}
