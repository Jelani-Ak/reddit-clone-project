package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.EditSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.SubredditMemberRequest;
import com.jelaniak.redditcloneproject.dto.request.TransferOwnershipRequest;
import com.jelaniak.redditcloneproject.dto.response.*;
import com.jelaniak.redditcloneproject.exception.subreddit.*;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Service
public class SubredditService {

    private static final Set<SubredditRole> ROLES_BELOW_OWNER = EnumSet.of(
            SubredditRole.SUBREDDIT_USER,
            SubredditRole.SUBREDDIT_MODERATOR,
            SubredditRole.SUBREDDIT_ADMIN
    );

    private static final Set<SubredditRole> MODERATOR_ROLES = EnumSet.of(
            SubredditRole.SUBREDDIT_MODERATOR,
            SubredditRole.SUBREDDIT_ADMIN,
            SubredditRole.SUBREDDIT_OWNER
    );

    private static final Set<SubredditRole> ADMIN_ROLES = EnumSet.of(
            SubredditRole.SUBREDDIT_ADMIN,
            SubredditRole.SUBREDDIT_OWNER
    );

    private final UserService userService;
    private final SubredditRepository subredditRepository;
    private final SubredditMembershipRepository subredditMembershipRepository;

    public SubredditService(
            UserService userService,
            SubredditRepository subredditRepository,
            SubredditMembershipRepository subredditMembershipRepository) {
        this.userService = userService;
        this.subredditRepository = subredditRepository;
        this.subredditMembershipRepository = subredditMembershipRepository;
    }

    public SubredditResponse getSubreddit(ObjectId subredditId) throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);

        List<SubredditMembership> subredditMembership =
                subredditMembershipRepository.findBySubredditId(subredditId);

        List<ObjectId> members = new ArrayList<>();
        List<ObjectId> moderators = new ArrayList<>();

        for (SubredditMembership membership : subredditMembership) {
            SubredditRole role = membership.getSubredditRole();
            ObjectId userId = membership.getUserId();

            if (role == SubredditRole.SUBREDDIT_USER) {
                members.add(userId);
            } else if (MODERATOR_ROLES.contains(role)) {
                moderators.add(userId);
            }
        }

        return new SubredditResponse(
                subredditId,
                subreddit.getSubredditName(),
                subreddit.getSubredditIcon(),
                subreddit.getSubredditBanner(),
                members,
                moderators
        );
    }

    @Transactional
    public ObjectId createSubreddit(CreateSubredditRequest createSubredditRequest) throws SubredditAlreadyExistsException, UserNotFoundException {
        if (!userService.existsByUserId(createSubredditRequest.userId()))
            throw new UserNotFoundException("Failed to find User with Id: " + createSubredditRequest.userId());

        if (subredditRepository.existsBySubredditName(createSubredditRequest.subredditName()))
            throw new SubredditAlreadyExistsException("Subreddit name already exists");


        Subreddit subreddit = new Subreddit.Builder()
                .subredditName(createSubredditRequest.subredditName())
                .subredditDescription(createSubredditRequest.subredditDescription())
                .build();

        subredditRepository.save(subreddit);

        subredditMembershipRepository.save(
                createMembership(
                        createSubredditRequest.userId(),
                        subreddit.getSubredditId(),
                        SubredditRole.SUBREDDIT_OWNER
                ));

        return subreddit.getSubredditId();
    }

    public String deleteSubreddit(ObjectId subredditId, ObjectId userId) throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);

        boolean isPermittedUser =
                subredditMembershipRepository.existsBySubredditIdAndUserIdAndSubredditRoleIn(
                        subredditId,
                        userId,
                        MODERATOR_ROLES
                );
        if (!isPermittedUser) return "You do not have permission to delete this Subreddit";

        subredditRepository.delete(subreddit);
        return "Subreddit, '" + subreddit.getSubredditName() + "' successfully deleted";
    }

    public ObjectId editSubreddit(EditSubredditRequest editSubredditRequest) throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(editSubredditRequest.subredditId());

        subreddit.setSubredditName(editSubredditRequest.subredditName());
        subreddit.setSubredditIcon(editSubredditRequest.subredditIcon());
        subreddit.setSubredditBanner(editSubredditRequest.subredditBanner());

        return subredditRepository.save(subreddit).getSubredditId();
    }

    private Subreddit findSubreddit(ObjectId subredditId) throws SubredditNotFoundException {
        return subredditRepository.findById(subredditId)
                .orElseThrow(() -> new SubredditNotFoundException(
                        "Failed to find Subreddit with id: " + subredditId
                ));
    }

    private SubredditMembership findMembership(ObjectId subredditId, ObjectId userId) throws SubredditMembershipNotFoundException {
        return subredditMembershipRepository.findBySubredditIdAndUserId(subredditId, userId)
                .orElseThrow(() -> new SubredditMembershipNotFoundException(
                        "Failed to find membership with UserId: " + userId + " and SubredditId: " +subredditId
                ));
    }

    private SubredditMembership createMembership(
            ObjectId userId,
            ObjectId subredditId,
            SubredditRole role
    ) {
        return new SubredditMembership.Builder()
                .userId(userId)
                .subredditId(subredditId)
                .subredditRole(role)
                .build();
    }

    private boolean userIsAMemberOfSubreddit(ObjectId subredditId, ObjectId userId) {
        return subredditMembershipRepository.existsByUserIdAndSubredditId(userId, subredditId);
    }

    public Page<SubredditSummaryResponse> getAllSubreddits() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("subredditName").ascending());

        return subredditRepository.findAll(pageable)
                .map(subreddit -> new SubredditSummaryResponse(
                        subreddit.getSubredditId(),
                        subreddit.getSubredditName(),
                        subreddit.getSubredditIcon(),
                        subreddit.getSubredditBanner()
                ));
    }

    // Not in use at the moment
    public Page<SubredditSummaryResponse> getAllSubredditsAsCustomPageable(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("subredditName").ascending()
        );

        return subredditRepository.findAll(pageable)
                .map(subreddit -> new SubredditSummaryResponse(
                        subreddit.getSubredditId(),
                        subreddit.getSubredditName(),
                        subreddit.getSubredditIcon(),
                        subreddit.getSubredditBanner()
                ));
    }

    public JoinSubredditResponse joinSubreddit(ObjectId subredditId, ObjectId userId)
            throws SubredditNotFoundException, UserNotFoundException, SubredditMemberAlreadyExistsException {
        Subreddit subreddit = findSubreddit(subredditId);

        if (!userService.existsByUserId(userId))
            throw new UserNotFoundException("Failed to find User with Id: " + userId);

        if (userIsAMemberOfSubreddit(subredditId, userId))
            throw new SubredditMemberAlreadyExistsException("Failed to join. You are a member of this Subreddit already");

        subredditMembershipRepository.save(
                createMembership(
                        userId,
                        subredditId,
                        SubredditRole.SUBREDDIT_USER
                ));

        return new JoinSubredditResponse(
                subreddit.getSubredditId(),
                subreddit.getSubredditName(),
                "You have joined " + subreddit.getSubredditName() + " successfully"
        );
    }

    public LeaveSubredditResponse leaveSubreddit(ObjectId subredditId, ObjectId userId)
            throws SubredditNotFoundException, UserNotFoundException, SubredditMembershipNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);
        SubredditMembership membership = findMembership(subredditId, userId);

        if (!userService.existsByUserId(userId))
            throw new UserNotFoundException("Failed to find User with Id: " + userId);

        subredditMembershipRepository.delete(membership);

        return new LeaveSubredditResponse(
                subreddit.getSubredditId(),
                subreddit.getSubredditName(),
                "You have left " + subreddit.getSubredditName() + " successfully"
        );
    }

    public List<SubredditLeftSideBarSummaryResponse> getUserSubreddits(ObjectId userId) throws UserNotFoundException {
        if (!userService.existsByUserId(userId))
            throw new UserNotFoundException("Failed to find User with Id: " + userId);

        List<ObjectId> subredditIds = subredditMembershipRepository.findAllUserMembershipsByUserId(userId)
                .stream()
                .map(SubredditMembership::getSubredditId)
                .toList();

        if (subredditIds.isEmpty())
            return Collections.emptyList();

        return subredditRepository.findBySubredditIdIn(subredditIds)
                .stream()
                .map(SubredditLeftSideBarSummaryResponse::new)
                .toList();
    }

    public SubredditMemberResponse updateMemberRole(
            ObjectId actorId,
            SubredditMemberRequest request
    ) throws SubredditMembershipNotFoundException, InsufficientPermissionsException, OwnershipTransferRequiredException {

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
    public TransferOwnershipResponse transferOwnership(
            ObjectId currentOwnerId,
            TransferOwnershipRequest request
    ) throws SubredditMembershipNotFoundException, InsufficientPermissionsException {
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
                && actorId == targetUserId
                && ROLES_BELOW_OWNER.contains(targetRequestedRole)) {
            throw new OwnershipTransferRequiredException(
                    "You cannot demote yourself without transferring ownership"
            );
        }
    }
}
