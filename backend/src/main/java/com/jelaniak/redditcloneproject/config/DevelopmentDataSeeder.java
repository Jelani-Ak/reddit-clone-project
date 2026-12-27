package com.jelaniak.redditcloneproject.config;

import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import com.jelaniak.redditcloneproject.model.user.User;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import com.jelaniak.redditcloneproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("dev")
@PropertySource("classpath:application-dev.properties")
public class DevelopmentDataSeeder implements ApplicationRunner {

    private final UserRepository userRepository;
    private final SubredditRepository subredditRepository;
    private final PasswordEncoder passwordEncoder;
    private final String devUserPassword;

    public DevelopmentDataSeeder(
            UserRepository userRepository,
            SubredditRepository subredditRepository,
            PasswordEncoder passwordEncoder,
            @Value("${dev.user.password}") String devUserPassword
    ) {
        this.userRepository = userRepository;
        this.subredditRepository = subredditRepository;
        this.passwordEncoder = passwordEncoder;
        this.devUserPassword = devUserPassword;
    }

    @Override
    public void run(ApplicationArguments args) {
        createDefaultTestUser();
        createDefaultTestSubreddits();
    }

    private void createDefaultTestUser() {
        if (
            userRepository.existsByUsername("user") ||
            userRepository.existsByUsername("moderator") ||
            userRepository.existsByUsername("admin") ||
            userRepository.existsByUsername("owner")
        ) {
            return;
        }

        String password = passwordEncoder.encode(devUserPassword);

        User devUser = new User.Builder()
                .username("user")
                .email("user@test.com")
                .password(password)
                .build();

        User devModerator = new User.Builder()
                .username("moderator")
                .email("moderator@test.com")
                .password(password)
                .build();

        User devAdmin = new User.Builder()
                .username("admin")
                .email("admin@test.com")
                .password(password)
                .build();

        User devOwner = new User.Builder()
                .username("owner")
                .email("owner@test.com")
                .password(password)
                .build();

        userRepository.saveAll(List.of(
                devUser,
                devModerator,
                devAdmin,
                devOwner
        ));
    }

    private void createDefaultTestSubreddits() {
        List<Subreddit> subredditList = new java.util.ArrayList<>(List.of());

        for (int i = 0; i < 10; i++) {
            String subredditName = "Test Subreddit Name " + i;

            if (subredditRepository.existsBySubredditName(subredditName)) {
                continue;
            }

            subredditList.add(new Subreddit.Builder()
                    .subredditName(subredditName)
                    .subredditDescription("Test Subreddit Description " + i)
                    .build()
            );
        }

        subredditRepository.saveAll(subredditList);
    }
}
