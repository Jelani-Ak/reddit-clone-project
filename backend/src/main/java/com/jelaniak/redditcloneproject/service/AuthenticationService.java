package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.auth.AuthenticationResponse;
import com.jelaniak.redditcloneproject.dto.auth.SignInRequest;
import com.jelaniak.redditcloneproject.dto.auth.SignUpRequest;
import com.jelaniak.redditcloneproject.exception.user.EmailAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.user.UserAlreadyExistsException;
import com.jelaniak.redditcloneproject.model.user.User;
import com.jelaniak.redditcloneproject.repository.UserRepository;
import com.jelaniak.redditcloneproject.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            JwtService jwtService,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager
    ) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public void register(SignUpRequest request) throws UserAlreadyExistsException, EmailAlreadyExistsException {
        boolean userExists = userRepository.existsByUsername(request.username());
        if (userExists) throw new UserAlreadyExistsException("Username is already taken");

        boolean emailExists = userRepository.existsByEmail(request.email());
        if (emailExists) throw new EmailAlreadyExistsException("Email is already registered");

        User user = new User.Builder()
                .username(request.username())
                .displayName(request.displayName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build();

        userRepository.save(user);
    }

    public AuthenticationResponse login(SignInRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String token = jwtService.generateToken(userDetails);

        return new AuthenticationResponse(
                token,
                user.getUserId().toString(),
                user.getUsername(),
                user.getDisplayName()
        );
    }
}
