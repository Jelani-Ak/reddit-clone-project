package com.jelaniak.redditcloneproject.controller;


import com.jelaniak.redditcloneproject.dto.auth.AuthenticationResponse;
import com.jelaniak.redditcloneproject.dto.auth.SignInRequestDTO;
import com.jelaniak.redditcloneproject.dto.auth.SignUpRequestDTO;
import com.jelaniak.redditcloneproject.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @Autowired
    public AuthenticationController(
            AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody SignUpRequestDTO request) {
        authenticationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @RequestBody SignInRequestDTO request
    ) {
        AuthenticationResponse response = authenticationService.login(request);

        return ResponseEntity.ok(response);
    }
}
