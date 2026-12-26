package com.jelaniak.redditcloneproject.dto.auth;

public record AuthenticationResponse(
        String token,
        String userId,
        String username,
        String displayName
) {
}
