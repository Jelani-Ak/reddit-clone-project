package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.SubredditMemberRequest;
import com.jelaniak.redditcloneproject.dto.response.SubredditMemberResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.InsufficientPermissionsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMembershipNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
class SubredditServiceUnitTest {

    @Mock
    private SubredditMembershipRepository subredditMembershipRepository;

    @Mock
    private SubredditRepository subredditRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private SubredditService subredditService;

    @Test
    void updateMemberRole_shouldThrowException_whenActorIsOrdinaryMember() {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_USER);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_MODERATOR
        );

        InsufficientPermissionsException exception = assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        System.out.println(exception.getMessage());

        assertEquals(
                "You are not permitted to change roles",
                exception.getMessage()
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }

    @Test
    void updateMemberRole_shouldThrowException_whenActorIsModeratorAndTargetIsModeratorPromotedToAdmin() {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_ADMIN
        );

        assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }


    @Test
    void updateMemberRole_shouldPass_whenActorIsModeratorAndTargetIsUserPromotedToModerator()
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        SubredditMembership targetMembership = new SubredditMembership();
        targetMembership.setUserId(targetUserId);
        targetMembership.setSubredditId(subredditId);
        targetMembership.setSubredditRole(SubredditRole.SUBREDDIT_USER);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, targetUserId))
                .thenReturn(Optional.of(targetMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_MODERATOR
        );

        SubredditMemberResponse response = subredditService.updateMemberRole(actorId, request);

        assertEquals(targetUserId, response.userId());
        assertEquals(SubredditRole.SUBREDDIT_MODERATOR, response.requestedRole());
        assertEquals(SubredditRole.SUBREDDIT_MODERATOR, targetMembership.getSubredditRole());

        verify(subredditMembershipRepository).save(targetMembership);
    }

    @Test
    void updateMemberRole_shouldPass_whenActorIsModeratorAndTargetIsModeratorDemotedToUser()
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        SubredditMembership targetMembership = new SubredditMembership();
        targetMembership.setUserId(targetUserId);
        targetMembership.setSubredditId(subredditId);
        targetMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, targetUserId))
                .thenReturn(Optional.of(targetMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_USER
        );

        SubredditMemberResponse response = subredditService.updateMemberRole(actorId, request);

        assertEquals(targetUserId, response.userId());
        assertEquals(SubredditRole.SUBREDDIT_USER, response.requestedRole());
        assertEquals(SubredditRole.SUBREDDIT_USER, targetMembership.getSubredditRole());

        verify(subredditMembershipRepository).save(targetMembership);
    }

    @Test
    void updateMemberRole_shouldThrowException_whenActorIsModeratorAndTargetIsUserBeingUpdatedToAdmin() {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        SubredditMembership targetMembership = new SubredditMembership();
        targetMembership.setUserId(targetUserId);
        targetMembership.setSubredditId(subredditId);
        targetMembership.setSubredditRole(SubredditRole.SUBREDDIT_USER);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_ADMIN
        );

        InsufficientPermissionsException exception = assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        System.out.println(exception.getMessage());

        assertEquals(
                "You are not permitted to assign this role",
                exception.getMessage()
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }

    @Test
    void updateMemberRole_shouldThrowException_whenActorIsModeratorAndTargetIsUserBeingUpdatedToOwner() {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(SubredditRole.SUBREDDIT_MODERATOR);

        SubredditMembership targetMembership = new SubredditMembership();
        targetMembership.setUserId(targetUserId);
        targetMembership.setSubredditId(subredditId);
        targetMembership.setSubredditRole(SubredditRole.SUBREDDIT_USER);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                SubredditRole.SUBREDDIT_OWNER
        );

        InsufficientPermissionsException exception = assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        System.out.println(exception.getMessage());

        assertEquals(
                "You are not permitted to assign this role",
                exception.getMessage()
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }
}