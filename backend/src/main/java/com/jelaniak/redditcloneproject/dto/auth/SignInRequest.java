package com.jelaniak.redditcloneproject.dto.auth;

public record SignInRequest(
        String username,
        String password
) {
}
