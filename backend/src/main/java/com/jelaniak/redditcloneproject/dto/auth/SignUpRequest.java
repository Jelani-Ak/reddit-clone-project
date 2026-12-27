package com.jelaniak.redditcloneproject.dto.auth;

public record SignUpRequest(

        String username,
        String displayName,
        String password,
        String email
) {}
