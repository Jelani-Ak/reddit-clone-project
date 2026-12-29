package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.response.subreddit.SubredditModeratorResponse;
import com.jelaniak.redditcloneproject.dto.response.subreddit.SubredditResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.model.user.User;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class SubredditServiceUnitTest {

    @Mock
    private UserService userService;

    @Mock
    private SubredditRepository subredditRepository;

    @Mock
    private SubredditMembershipService subredditMembershipService;

    @InjectMocks
    private SubredditService subredditService;

    @Test
    void getSubreddit_shouldReturnSubredditWithModeratorDetails()
            throws SubredditNotFoundException {
        User owner = new User.Builder()
                .username("owner")
                .displayName("Community Owner")
                .build();

        User admin = new User.Builder()
                .username("admin")
                .displayName("Community Admin")
                .build();

        ObjectId subredditId = new ObjectId();
        ObjectId ownerId = owner.getUserId();
        ObjectId adminId = admin.getUserId();

        Subreddit subreddit = new Subreddit.Builder()
                .subredditName("java")
                .subredditDescription("Java programming")
                .build();

        SubredditMembership ownerMembership = new SubredditMembership.Builder()
                .userId(ownerId)
                .subredditId(subredditId)
                .subredditRole(SubredditRole.SUBREDDIT_OWNER)
                .build();

        SubredditMembership adminMembership = new SubredditMembership.Builder()
                .userId(adminId)
                .subredditId(subredditId)
                .subredditRole(SubredditRole.SUBREDDIT_ADMIN)
                .build();

        when(subredditRepository.findById(subredditId))
                .thenReturn(Optional.of(subreddit));

        when(subredditMembershipService.countMembers(subredditId))
                .thenReturn(10L);

        when(subredditMembershipService.findModerators(subredditId))
                .thenReturn(List.of(ownerMembership, adminMembership));

        when(userService.findAllByUserIds(List.of(ownerId, adminId)))
                .thenReturn(List.of(owner, admin));

        SubredditResponse response = subredditService.getSubreddit(subredditId);

        assertEquals(subreddit.getSubredditId(), response.subredditId());
        assertEquals(subreddit.getSubredditName(), response.subredditName());
        assertEquals(subreddit.getSubredditDescription(), response.subredditDescription());
        assertEquals(10L, response.memberCount());

        assertEquals(2, response.moderators().size());

        SubredditModeratorResponse ownerResponse = response.moderators().get(0);
        assertEquals(ownerId, ownerResponse.userId());
        assertEquals(owner.getDisplayName(), ownerResponse.displayName());
        assertEquals(SubredditRole.SUBREDDIT_OWNER, ownerResponse.subredditRole());

        SubredditModeratorResponse adminResponse = response.moderators().get(1);
        assertEquals(adminId, adminResponse.userId());
        assertEquals(admin.getDisplayName(), adminResponse.displayName());
        assertEquals(SubredditRole.SUBREDDIT_ADMIN, adminResponse.subredditRole());
    }

    @Test
    void getSubreddit_shouldReturnEmptyModeratorList_whenNoModeratorsExist()
            throws SubredditNotFoundException {
        ObjectId subredditId = new ObjectId();

        Subreddit subreddit = new Subreddit.Builder()
                .subredditName("java")
                .subredditDescription("Java programming")
                .build();

        when(subredditRepository.findById(subredditId))
                .thenReturn(Optional.of(subreddit));

        when(subredditMembershipService.countMembers(subredditId))
                .thenReturn(5L);

        when(subredditMembershipService.findModerators(subredditId))
                .thenReturn(List.of());

        SubredditResponse response = subredditService.getSubreddit(subredditId);

        assertEquals(subreddit.getSubredditId(), response.subredditId());
        assertEquals(5L, response.memberCount());
        assertTrue(response.moderators().isEmpty());

        verify(userService, never()).findAllByUserIds(any());
    }

    @Test
    void getSubreddit_shouldThrowException_whenModeratorUserIsMissing() {
        User moderator = new User.Builder()
                .username("moderator")
                .displayName("Community Moderator")
                .build();

        Subreddit subreddit = new Subreddit.Builder()
                .subredditName("java")
                .subredditDescription("Java programming")
                .build();

        SubredditMembership subredditMembership = new SubredditMembership.Builder()
                .userId(moderator.getUserId())
                .subredditId(subreddit.getSubredditId())
                .subredditRole(SubredditRole.SUBREDDIT_MODERATOR)
                .build();

        when(subredditRepository.findById(subreddit.getSubredditId()))
                .thenReturn(Optional.of(subreddit));

        when(subredditMembershipService.findModerators(subreddit.getSubredditId()))
                .thenReturn(List.of(subredditMembership));

        when(userService.findAllByUserIds(anyCollection()))
                .thenReturn(List.of());

        assertThrows(IllegalStateException.class,
                () -> subredditService.getSubreddit(subreddit.getSubredditId()));

        verify(userService).findAllByUserIds(anyCollection());
    }

    @Test
    void getSubreddit_shouldThrowException_whenSubredditDoesNotExist() {
        ObjectId subredditId = new ObjectId();

        when(subredditRepository.findById(subredditId))
                .thenReturn(Optional.empty());

        assertThrows(SubredditNotFoundException.class,
                () -> subredditService.getSubreddit(subredditId));

        verify(subredditRepository).findById(any());
    }
}
