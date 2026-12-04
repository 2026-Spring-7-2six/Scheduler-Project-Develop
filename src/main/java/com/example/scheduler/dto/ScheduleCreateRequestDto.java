package com.example.scheduler.dto;

public record ScheduleCreateRequestDto (
    Integer userId,
    String title,
    String content
) {}