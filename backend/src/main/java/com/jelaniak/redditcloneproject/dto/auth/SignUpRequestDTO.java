package com.jelaniak.redditcloneproject.dto.auth;

public record SignUpRequestDTO(
        String username,
        String displayName,
        String password,
        String email
) {
}
