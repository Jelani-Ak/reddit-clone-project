package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.subreddit.SubredditMemberRequest;
import com.jelaniak.redditcloneproject.dto.request.subreddit.TransferOwnershipRequest;
import com.jelaniak.redditcloneproject.dto.response.subreddit.SubredditMemberResponse;
import com.jelaniak.redditcloneproject.dto.response.subreddit.TransferOwnershipResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.InsufficientPermissionsException;
import com.jelaniak.redditcloneproject.exception.subreddit.OwnershipTransferRequiredException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMembershipNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

import static com.jelaniak.redditcloneproject.model.subreddit.SubredditRole.*;

@Service
public class SubredditMembershipService {

    private final SubredditMembershipRepository subredditMembershipRepository;

    public SubredditMembershipService(
            SubredditMembershipRepository subredditMembershipRepository) {
        this.subredditMembershipRepository = subredditMembershipRepository;
    }

    public boolean isMemberOfSubreddit(ObjectId subredditId, ObjectId userId) {
        return subredditMembershipRepository.existsByUserIdAndSubredditId(userId, subredditId);
    }

    public long countMembers(ObjectId subredditId) {
        return subredditMembershipRepository.countBySubredditId(subredditId);
    }

    public List<SubredditMembership> findModerators(ObjectId subredditId) {
        return subredditMembershipRepository
                .findBySubredditIdAndSubredditRoleIn(subredditId, MODERATOR_ROLES);
    }

    public SubredditMembership findMembership(ObjectId subredditId, ObjectId userId) throws SubredditMembershipNotFoundException {
        return subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, userId)
                .orElseThrow(() -> new SubredditMembershipNotFoundException(
                        "Failed to find membership with UserId: " + userId + " and SubredditId: " +subredditId
                ));
    }

    public List<SubredditMembership> findBySubredditId(ObjectId subredditId) {
        return subredditMembershipRepository.findBySubredditId(subredditId);
    }

    public List<ObjectId> findAllUserMemberships(ObjectId userId) {
        return subredditMembershipRepository.findAllUserMembershipsByUserId(userId)
                .stream()
                .map(SubredditMembership::getSubredditId)
                .toList();
    }

    public void createMembership(ObjectId userId, ObjectId subredditId, SubredditRole role) {
        subredditMembershipRepository.save(new SubredditMembership.Builder()
                .userId(userId)
                .subredditId(subredditId)
                .subredditRole(role)
                .build()
        );
    }

    public void deleteMembership(SubredditMembership subredditMembership) {
        subredditMembershipRepository.delete(subredditMembership);
    }

    public boolean hasRole(ObjectId subredditId, ObjectId userId, Collection<SubredditRole> subredditRole) {
        return subredditMembershipRepository.existsBySubredditIdAndUserIdAndSubredditRoleIn(subredditId, userId, subredditRole);
    }

    public SubredditMemberResponse updateMemberRole(ObjectId actorId, SubredditMemberRequest request)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException, OwnershipTransferRequiredException {

        SubredditMembership actorMembership = findMembership(
                request.subredditId(),
                actorId
        );

        validateRoleChange(
                actorMembership.getSubredditRole(),
                request.targetRequestedRole(),
                actorId,
                request.targetUserId()
        );

        SubredditMembership targetMembership = findMembership(
                request.subredditId(),
                request.targetUserId()
        );

        targetMembership.setSubredditRole(request.targetRequestedRole());

        subredditMembershipRepository.save(targetMembership);

        return new SubredditMemberResponse(
                request.targetUserId(),
                request.targetRequestedRole()
        );
    }

    @Transactional
    public TransferOwnershipResponse transferOwnership(ObjectId currentOwnerId, TransferOwnershipRequest request)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException {
        if (currentOwnerId.equals(request.newOwnerId())) {
            throw new IllegalArgumentException("You are already the subreddit owner");
        }

        SubredditMembership currentOwner = findMembership(
                request.subredditId(),
                currentOwnerId
        );

        if (currentOwner.getSubredditRole() != SubredditRole.SUBREDDIT_OWNER) {
            throw new InsufficientPermissionsException(
                    "Only the subreddit owner can transfer ownership"
            );
        }

        SubredditMembership newOwner = findMembership(
                request.subredditId(),
                request.newOwnerId()
        );

        currentOwner.setSubredditRole(SubredditRole.SUBREDDIT_ADMIN);
        newOwner.setSubredditRole(SubredditRole.SUBREDDIT_OWNER);

        subredditMembershipRepository.saveAll(
                List.of(currentOwner, newOwner)
        );

        return new TransferOwnershipResponse(
                currentOwnerId,
                request.newOwnerId(),
                newOwner.getSubredditRole(),
                "Successfully transferred ownership from " + currentOwner + " to " + request.newOwnerId()
        );
    }

    private void validateRoleChange(
            SubredditRole actorRole,
            SubredditRole targetRequestedRole,
            ObjectId actorId,
            ObjectId targetUserId
    ) throws InsufficientPermissionsException, OwnershipTransferRequiredException {
        if (actorRole == SubredditRole.SUBREDDIT_USER) {
            throw new InsufficientPermissionsException(
                    "You are not permitted to change roles"
            );
        }

        if (actorRole == SubredditRole.SUBREDDIT_MODERATOR
                && ADMIN_ROLES.contains(targetRequestedRole)) {
            throw new InsufficientPermissionsException(
                    "You are not permitted to assign this role"
            );
        }

        if (actorRole == SubredditRole.SUBREDDIT_ADMIN
                && targetRequestedRole == SubredditRole.SUBREDDIT_OWNER) {
            throw new InsufficientPermissionsException(
                    "You are not permitted to assign this role"
            );
        }

        if (actorRole == SubredditRole.SUBREDDIT_OWNER
                && actorId.equals(targetUserId)
                && ROLES_BELOW_OWNER.contains(targetRequestedRole)) {
            throw new OwnershipTransferRequiredException(
                    "You cannot demote yourself without transferring ownership"
            );
        }
    }
}
