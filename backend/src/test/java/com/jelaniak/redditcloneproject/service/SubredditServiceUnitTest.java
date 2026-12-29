package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.SubredditMemberRequest;
import com.jelaniak.redditcloneproject.dto.request.TransferOwnershipRequest;
import com.jelaniak.redditcloneproject.dto.response.SubredditMemberResponse;
import com.jelaniak.redditcloneproject.dto.response.TransferOwnershipResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.InsufficientPermissionsException;
import com.jelaniak.redditcloneproject.exception.subreddit.OwnershipTransferRequiredException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMembershipNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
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

    @ParameterizedTest
    @CsvSource({
            "SUBREDDIT_USER, SUBREDDIT_MODERATOR, 'You are not permitted to change roles'",
            "SUBREDDIT_USER, SUBREDDIT_ADMIN, 'You are not permitted to change roles'",
            "SUBREDDIT_USER, SUBREDDIT_OWNER, 'You are not permitted to change roles'",
            "SUBREDDIT_MODERATOR, SUBREDDIT_ADMIN, 'You are not permitted to assign this role'",
            "SUBREDDIT_MODERATOR, SUBREDDIT_OWNER, 'You are not permitted to assign this role'",
            "SUBREDDIT_ADMIN, SUBREDDIT_OWNER, 'You are not permitted to assign this role'"
    })
    void updateMemberRole_shouldThrowException_whenActorAssignsRoleWithInsufficientPermissions(
            SubredditRole actorRole, SubredditRole requestedRole, String expectedMessage) {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(actorRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                requestedRole
        );

        InsufficientPermissionsException exception = assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        System.out.println(exception.getMessage());

        assertEquals(
                expectedMessage,
                exception.getMessage()
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }

    @ParameterizedTest
    @CsvSource({
            "SUBREDDIT_MODERATOR, SUBREDDIT_USER, SUBREDDIT_MODERATOR",
            "SUBREDDIT_MODERATOR, SUBREDDIT_MODERATOR, SUBREDDIT_USER",

            "SUBREDDIT_ADMIN, SUBREDDIT_USER, SUBREDDIT_MODERATOR",
            "SUBREDDIT_ADMIN, SUBREDDIT_USER, SUBREDDIT_ADMIN",
            "SUBREDDIT_ADMIN, SUBREDDIT_MODERATOR, SUBREDDIT_ADMIN",
            "SUBREDDIT_ADMIN, SUBREDDIT_MODERATOR, SUBREDDIT_USER",
            "SUBREDDIT_ADMIN, SUBREDDIT_ADMIN, SUBREDDIT_MODERATOR",
            "SUBREDDIT_ADMIN, SUBREDDIT_ADMIN, SUBREDDIT_USER",

            "SUBREDDIT_OWNER, SUBREDDIT_USER, SUBREDDIT_MODERATOR",
            "SUBREDDIT_OWNER, SUBREDDIT_USER, SUBREDDIT_ADMIN",
            "SUBREDDIT_OWNER, SUBREDDIT_MODERATOR, SUBREDDIT_ADMIN",
            "SUBREDDIT_OWNER, SUBREDDIT_MODERATOR, SUBREDDIT_USER",
            "SUBREDDIT_OWNER, SUBREDDIT_ADMIN, SUBREDDIT_MODERATOR",
            "SUBREDDIT_OWNER, SUBREDDIT_ADMIN, SUBREDDIT_USER"
    })
    void updateMemberRole_shouldPass_whenActorAssignsRoleWithPermission(
            SubredditRole actorRole, SubredditRole targetCurrentRole, SubredditRole targetRequestedRole)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException, OwnershipTransferRequiredException {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(actorRole);

        SubredditMembership targetMembership = new SubredditMembership();
        targetMembership.setUserId(targetUserId);
        targetMembership.setSubredditId(subredditId);
        targetMembership.setSubredditRole(targetCurrentRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, targetUserId))
                .thenReturn(Optional.of(targetMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                targetRequestedRole
        );

        SubredditMemberResponse response = subredditService.updateMemberRole(actorId, request);

        assertEquals(targetUserId, response.userId());
        assertEquals(targetRequestedRole, response.requestedRole());
        assertEquals(targetRequestedRole, targetMembership.getSubredditRole());

        verify(subredditMembershipRepository).save(targetMembership);
    }

    @ParameterizedTest
    @CsvSource({
            "SUBREDDIT_MODERATOR, SUBREDDIT_USER",
            "SUBREDDIT_ADMIN, SUBREDDIT_USER",
            "SUBREDDIT_ADMIN, SUBREDDIT_MODERATOR"
    })
    void updateMemberRole_shouldPass_whenNonOwnerDemotesThemselves(
            SubredditRole actorRole, SubredditRole targetRequestedRole)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException, OwnershipTransferRequiredException {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = actorId;

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(actorRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                targetRequestedRole
        );

        SubredditMemberResponse response = subredditService.updateMemberRole(actorId, request);

        assertEquals(targetUserId, response.userId());
        assertEquals(targetRequestedRole, response.requestedRole());
        assertEquals(targetRequestedRole, actorMembership.getSubredditRole());

        verify(subredditMembershipRepository).save(actorMembership);
    }

    @ParameterizedTest
    @CsvSource({
            "SUBREDDIT_OWNER, SUBREDDIT_USER",
            "SUBREDDIT_OWNER, SUBREDDIT_MODERATOR",
            "SUBREDDIT_OWNER, SUBREDDIT_ADMIN"
    })
    void updateMemberRole_shouldThrowException_whenOwnerDemotesThemselves(
            SubredditRole actorRole, SubredditRole targetRequestedRole) {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId targetUserId = actorId;

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(actorId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(actorRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(actorMembership));

        SubredditMemberRequest request = new SubredditMemberRequest(
                subredditId,
                targetUserId,
                targetRequestedRole
        );

        OwnershipTransferRequiredException exception = assertThrows(
                OwnershipTransferRequiredException.class,
                () -> subredditService.updateMemberRole(actorId, request)
        );

        System.out.println(exception.getMessage());

        assertEquals(
                "You cannot demote yourself without transferring ownership",
                exception.getMessage()
        );

        verify(subredditMembershipRepository, never()).save(any(SubredditMembership.class));
    }

    @ParameterizedTest
    @EnumSource(
            value = SubredditRole.class,
            names = {
                    "SUBREDDIT_USER",
                    "SUBREDDIT_MODERATOR",
                    "SUBREDDIT_ADMIN"
            }
    )
    void transferOwnership_shouldThrowException_whenActorIsNotOwner(SubredditRole actorRole) {

        ObjectId subredditId = new ObjectId();
        ObjectId currentOwnerId = new ObjectId();
        ObjectId newOwnerId = new ObjectId();

        SubredditMembership actorMembership = new SubredditMembership();
        actorMembership.setUserId(currentOwnerId);
        actorMembership.setSubredditId(subredditId);
        actorMembership.setSubredditRole(actorRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, currentOwnerId))
                .thenReturn(Optional.of(actorMembership));

        TransferOwnershipRequest request = new TransferOwnershipRequest(
                subredditId,
                newOwnerId
        );

        assertThrows(
                InsufficientPermissionsException.class,
                () -> subredditService.transferOwnership(currentOwnerId, request)
        );

        verify(subredditMembershipRepository, never())
                .saveAll(anyList());
    }

    @ParameterizedTest
    @EnumSource(
            value = SubredditRole.class,
            names = {
                    "SUBREDDIT_USER",
                    "SUBREDDIT_MODERATOR",
                    "SUBREDDIT_ADMIN"
            }
    )
    void transferOwnership_shouldPass_whenActorIsOwner(SubredditRole targetCurrentRole)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException {

        ObjectId subredditId = new ObjectId();
        ObjectId actorId = new ObjectId();
        ObjectId newOwnerId = new ObjectId();

        SubredditMembership currentOwnerMembership = new SubredditMembership();
        currentOwnerMembership.setUserId(actorId);
        currentOwnerMembership.setSubredditId(subredditId);
        currentOwnerMembership.setSubredditRole(SubredditRole.SUBREDDIT_OWNER);

        SubredditMembership newOwnerMembership = new SubredditMembership();
        newOwnerMembership.setUserId(newOwnerId);
        newOwnerMembership.setSubredditId(subredditId);
        newOwnerMembership.setSubredditRole(targetCurrentRole);

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, actorId))
                .thenReturn(Optional.of(currentOwnerMembership));

        when(subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, newOwnerId))
                .thenReturn(Optional.of(newOwnerMembership));

        TransferOwnershipRequest request = new TransferOwnershipRequest(
                subredditId,
                newOwnerId
        );

        TransferOwnershipResponse response = subredditService.transferOwnership(actorId, request);

        assertEquals(newOwnerId, response.newOwnerId());
        assertEquals(SubredditRole.SUBREDDIT_OWNER, newOwnerMembership.getSubredditRole());
        assertEquals(SubredditRole.SUBREDDIT_ADMIN, currentOwnerMembership.getSubredditRole());

        verify(subredditMembershipRepository).saveAll(
                List.of(currentOwnerMembership, newOwnerMembership)
        );
    }
}