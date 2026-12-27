package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.EditSubredditRequest;
import com.jelaniak.redditcloneproject.dto.response.SubredditResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditNotFoundException;
import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import com.jelaniak.redditcloneproject.repository.SubredditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubredditRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

@Service
public class SubredditService {

    private final SubredditRepository subredditRepository;
    private final SubredditMembershipRepository subredditMembershipRepository;

    private static final Set<SubredditRole> MODERATOR_ROLES = EnumSet.of(
            SubredditRole.SUBREDDIT_MODERATOR,
            SubredditRole.SUBREDDIT_ADMIN,
            SubredditRole.SUBREDDIT_OWNER
    );

    public SubredditService(
            SubredditRepository subredditRepository,
            SubredditMembershipRepository subredditMembershipRepository) {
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
    public ObjectId createSubreddit(CreateSubredditRequest createSubredditRequest) throws SubredditAlreadyExistsException {
        if (subredditRepository.existsBySubredditName(createSubredditRequest.subredditName())) {
            throw new SubredditAlreadyExistsException("Subreddit name already exists");
        }

        Subreddit subreddit = new Subreddit.Builder()
                .subredditName(createSubredditRequest.subredditName())
                .build();

        subredditRepository.save(subreddit);

        SubredditMembership membership = new SubredditMembership.Builder()
                .userId(createSubredditRequest.userId())
                .subredditRole(SubredditRole.SUBREDDIT_OWNER)
                .subredditId(subreddit.getSubredditId())
                .build();

        subredditMembershipRepository.save(membership);

        return subreddit.getSubredditId();
    }

    public String deleteSubreddit(ObjectId subredditId, ObjectId userId) throws SubredditNotFoundException {
        Subreddit subreddit = findSubreddit(subredditId);
        List<SubredditRole> roles = List.of(
                SubredditRole.SUBREDDIT_MODERATOR,
                SubredditRole.SUBREDDIT_ADMIN,
                SubredditRole.SUBREDDIT_OWNER
        );

        boolean isPermittedUser = subredditMembershipRepository.existsBySubredditIdAndUserIdAndSubredditRoleIn(subredditId, userId, roles);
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

    public Subreddit findSubreddit(ObjectId subredditId) throws SubredditNotFoundException {
        return subredditRepository.findById(subredditId)
                .orElseThrow(() -> new SubredditNotFoundException(
                        "Failed to find Sub-Reddit with id: " + subredditId
                ));
    }
}
