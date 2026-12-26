package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.EditSubRedditRequest;
import com.jelaniak.redditcloneproject.exception.subreddit.SubRedditAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubRedditNotFoundException;
import com.jelaniak.redditcloneproject.model.subReddit.SubReddit;
import com.jelaniak.redditcloneproject.model.subReddit.SubRedditRole;
import com.jelaniak.redditcloneproject.repository.SubRedditMembershipRepository;
import com.jelaniak.redditcloneproject.repository.SubRedditRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubRedditService {

    private final SubRedditRepository subRedditRepository;
    private final SubRedditMembershipRepository subRedditMembershipRepository;

    public SubRedditService(
            SubRedditRepository subRedditRepository,
            SubRedditMembershipRepository subRedditMembershipRepository) {
        this.subRedditRepository = subRedditRepository;
        this.subRedditMembershipRepository = subRedditMembershipRepository;
    }

    public ObjectId createSubReddit(CreateSubredditRequest createSubredditRequest) {
        try {
            if (subRedditRepository.existsBySubRedditName(createSubredditRequest.subRedditName())) {
                throw new SubRedditAlreadyExistsException("Subreddit name already exists");
            }
        } catch (SubRedditAlreadyExistsException e) {
            throw new RuntimeException(e);
        }

        SubReddit subReddit = new SubReddit.Builder()
                .subRedditId(new ObjectId())
                .subRedditName(createSubredditRequest.subRedditName())
                .build();

        return subRedditRepository.save(subReddit).getSubRedditId();
    }

    public String deleteSubreddit(ObjectId subRedditId, ObjectId userId) throws SubRedditNotFoundException {
        SubReddit subReddit = findSubReddit(subRedditId);
        List<SubRedditRole> roles = List.of(
                SubRedditRole.MODERATOR,
                SubRedditRole.SUBREDDIT_ADMIN
        );

        boolean isPermittedUser = subRedditMembershipRepository.existsBySubRedditIdAndUserIdAndSubRedditRoleIn(subRedditId, userId, roles);
        if (!isPermittedUser) return "You do not have permission to delete this Subreddit";

        subRedditRepository.delete(subReddit);
        return "Subreddit, '" + subReddit.getSubRedditName() + "' successfully deleted";
    }

    public ObjectId editSubReddit(EditSubRedditRequest editSubRedditRequest) throws SubRedditNotFoundException {
        SubReddit subReddit = findSubReddit(editSubRedditRequest.subRedditId());

        subReddit.setSubRedditName(editSubRedditRequest.subRedditName());
        subReddit.setSubRedditIcon(editSubRedditRequest.subRedditIcon());
        subReddit.setSubRedditBanner(editSubRedditRequest.subRedditBanner());

        return subRedditRepository.save(subReddit).getSubRedditId();
    }

    public SubReddit findSubReddit(ObjectId subRedditId) throws SubRedditNotFoundException {
        SubReddit subReddit = subRedditRepository.findById(subRedditId)
                .orElseThrow(() -> new SubRedditNotFoundException("Failed to find Sub-Reddit with id: " + subRedditId));

        return subReddit;
    }
}
