package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.EditSubredditRequest;
import com.jelaniak.redditcloneproject.dto.response.*;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMemberAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMembershipNotFoundException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditNotFoundException;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.jelaniak.redditcloneproject.model.subreddit.SubredditRole.MODERATOR_ROLES;


@Service
public class SubredditService {

    private final UserService userService;
    private final SubredditRepository subredditRepository;
    private final SubredditMembershipService subredditMembershipService;

    public SubredditService(
            UserService userService,
            SubredditRepository subredditRepository,
            SubredditMembershipService subredditMembershipService) {
        this.userService = userService;
        this.subredditRepository = subredditRepository;
        this.subredditMembershipService = subredditMembershipService;
    }

    public SubredditResponse getSubreddit(ObjectId subredditId)
            throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);

        List<SubredditMembership> subredditMembership =
                subredditMembershipService.findBySubredditId(subredditId);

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
    public ObjectId createSubreddit(CreateSubredditRequest createSubredditRequest)
            throws SubredditAlreadyExistsException, UserNotFoundException {
        if (!userService.existsByUserId(createSubredditRequest.userId()))
            throw new UserNotFoundException("Failed to find User with Id: " + createSubredditRequest.userId());

        if (subredditRepository.existsBySubredditName(createSubredditRequest.subredditName()))
            throw new SubredditAlreadyExistsException("Subreddit name already exists");


        Subreddit subreddit = new Subreddit.Builder()
                .subredditName(createSubredditRequest.subredditName())
                .subredditDescription(createSubredditRequest.subredditDescription())
                .build();

        subredditRepository.save(subreddit);

        subredditMembershipService.createMembership(
                createSubredditRequest.userId(),
                subreddit.getSubredditId(),
                SubredditRole.SUBREDDIT_OWNER
        );

        return subreddit.getSubredditId();
    }

    public String deleteSubreddit(ObjectId subredditId, ObjectId userId)
            throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);

        boolean isPermittedUser =
                subredditMembershipService.hasRole(
                        subredditId,
                        userId,
                        MODERATOR_ROLES
                );
        if (!isPermittedUser) return "You do not have permission to delete this Subreddit";

        subredditRepository.delete(subreddit);
        return "Subreddit, '" + subreddit.getSubredditName() + "' successfully deleted";
    }

    public ObjectId editSubreddit(EditSubredditRequest editSubredditRequest)
            throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(editSubredditRequest.subredditId());

        subreddit.setSubredditName(editSubredditRequest.subredditName());
        subreddit.setSubredditIcon(editSubredditRequest.subredditIcon());
        subreddit.setSubredditBanner(editSubredditRequest.subredditBanner());

        return subredditRepository.save(subreddit).getSubredditId();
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

        if (subredditMembershipService.isMemberOfSubreddit(subredditId, userId))
            throw new SubredditMemberAlreadyExistsException("Failed to join. You are a member of this Subreddit already");

        subredditMembershipService.createMembership(
                userId,
                subredditId,
                SubredditRole.SUBREDDIT_USER
        );

        return new JoinSubredditResponse(
                subreddit.getSubredditId(),
                subreddit.getSubredditName(),
                "You have joined " + subreddit.getSubredditName() + " successfully"
        );
    }

    public LeaveSubredditResponse leaveSubreddit(ObjectId subredditId, ObjectId userId)
            throws SubredditNotFoundException, UserNotFoundException, SubredditMembershipNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);
        SubredditMembership membership = subredditMembershipService.findMembership(subredditId, userId);

        if (!userService.existsByUserId(userId))
            throw new UserNotFoundException("Failed to find User with Id: " + userId);

        subredditMembershipService.deleteMembership(membership);

        return new LeaveSubredditResponse(
                subreddit.getSubredditId(),
                subreddit.getSubredditName(),
                "You have left " + subreddit.getSubredditName() + " successfully"
        );
    }

    public List<SubredditLeftSideBarSummaryResponse> getUserSubreddits(ObjectId userId)
            throws UserNotFoundException {
        if (!userService.existsByUserId(userId))
            throw new UserNotFoundException("Failed to find User with Id: " + userId);

        List<ObjectId> subredditIds = subredditMembershipService.findAllUserMemberships(userId);
        if (subredditIds.isEmpty())
            return Collections.emptyList();

        return subredditRepository.findBySubredditIdIn(subredditIds)
                .stream()
                .map(SubredditLeftSideBarSummaryResponse::new)
                .toList();
    }

    private Subreddit findSubreddit(ObjectId subredditId)
            throws SubredditNotFoundException {
        return subredditRepository.findById(subredditId)
                .orElseThrow(() -> new SubredditNotFoundException(
                        "Failed to find Subreddit with id: " + subredditId
                ));
    }
}
