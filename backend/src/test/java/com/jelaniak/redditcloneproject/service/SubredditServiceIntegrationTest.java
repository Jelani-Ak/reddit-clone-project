package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

@SpringBootTest
@ActiveProfiles("test")
class SubredditServiceIntegrationTest {

    @Autowired
    private SubredditService subredditService;

    @Autowired
    private SubredditRepository subredditRepository;

    @MockBean
    private SubredditMembershipRepository subredditMembershipRepository;

    @BeforeEach
    void setUp() {
        subredditRepository.deleteAll();
        subredditMembershipRepository.deleteAll();
    }
    
    @AfterAll
    void tearDown() {
        subredditRepository.deleteAll();
        subredditMembershipRepository.deleteAll();
    }

    @Test
    void createSubreddit_shouldRollback_whenMembershipCreationFails() {

        String subredditName = "transaction-test";
        String subredditDescription = "transaction-test-description";

        CreateSubredditRequest request = new CreateSubredditRequest(
                new ObjectId(),
                subredditName,
                subredditDescription
        );

        doThrow(new RuntimeException("Simulated failure"))
                .when(subredditMembershipRepository)
                .save(any(SubredditMembership.class));

        System.out.println("Before: " + subredditRepository.existsBySubredditName(subredditName));

        assertThrows(UserNotFoundException.class,
                () -> subredditService.createSubreddit(request));


        System.out.println("After: " + subredditRepository.existsBySubredditName(subredditName));

        assertFalse(
                subredditRepository.existsBySubredditName(subredditName)
        );
    }
}