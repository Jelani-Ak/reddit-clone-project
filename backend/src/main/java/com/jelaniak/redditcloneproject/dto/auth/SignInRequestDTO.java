package com.jelaniak.redditcloneproject.dto.auth;

public record SignInRequestDTO(
        String username,
        String password
) {
}
