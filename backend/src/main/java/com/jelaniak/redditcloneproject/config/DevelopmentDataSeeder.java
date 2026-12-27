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
        if (userRepository.existsByUsername("test")) {
            return;
        }

        User devUser = new User.Builder()
                .username("test")
                .email("test@test.com")
                .password(passwordEncoder.encode(devUserPassword))
                .build();

        userRepository.save(devUser);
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
