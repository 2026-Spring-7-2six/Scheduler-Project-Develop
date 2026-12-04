package com.example.scheduler.dto;

import com.example.scheduler.entity.User;

public record LoginResponseDto (
    Integer id
) {
    public LoginResponseDto(User user) {
        this(
            user.getId()
        );
    }
}
