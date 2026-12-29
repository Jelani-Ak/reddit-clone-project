package com.jelaniak.redditcloneproject.controller;

import com.jelaniak.redditcloneproject.dto.request.subreddit.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.subreddit.DeleteSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.subreddit.SubredditMemberRequest;
import com.jelaniak.redditcloneproject.dto.request.subreddit.TransferOwnershipRequest;
import com.jelaniak.redditcloneproject.dto.response.subreddit.*;
import com.jelaniak.redditcloneproject.exception.subreddit.*;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.security.CustomUserDetails;
import com.jelaniak.redditcloneproject.service.SubredditMembershipService;
import com.jelaniak.redditcloneproject.service.SubredditService;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/")
public class SubredditController {

    private final SubredditService subredditService;
    private final SubredditMembershipService subredditMembershipService;

    public SubredditController(
            SubredditService subredditService,
            SubredditMembershipService subredditMembershipService) {
        this.subredditService = subredditService;
        this.subredditMembershipService = subredditMembershipService;
    }

    @PostMapping(value = "subreddit")
    public ResponseEntity<ObjectId> createSubreddit(@RequestBody CreateSubredditRequest request)
            throws SubredditAlreadyExistsException, UserNotFoundException {
        return new ResponseEntity<>(subredditService.createSubreddit(request), HttpStatus.CREATED);
    }

    @DeleteMapping(value = "subreddits")
    public ResponseEntity<String> deleteSubreddit(@RequestBody DeleteSubredditRequest request)
            throws SubredditNotFoundException {
        return new ResponseEntity<>(subredditService.deleteSubreddit(request.subredditId(), request.userId()), HttpStatus.ACCEPTED);
    }

    @GetMapping("subreddits/{subredditId}")
    public ResponseEntity<SubredditResponse> getSubreddit(@PathVariable ObjectId subredditId)
            throws SubredditNotFoundException {
        return new ResponseEntity<>(subredditService.getSubreddit(subredditId), HttpStatus.OK);
    }

    @PostMapping("subreddits/{subredditId}/join")
    public ResponseEntity<JoinSubredditResponse> joinSubreddit(@PathVariable ObjectId subredditId, @AuthenticationPrincipal CustomUserDetails principal)
            throws UserNotFoundException, SubredditNotFoundException, SubredditMemberAlreadyExistsException {
        return new ResponseEntity<>(subredditService.joinSubreddit(subredditId, principal.getUserId()), HttpStatus.OK);
    }

    @PostMapping("subreddits/{subredditId}/leave")
    public ResponseEntity<LeaveSubredditResponse> leaveSubreddit(@PathVariable ObjectId subredditId, @AuthenticationPrincipal CustomUserDetails principal)
            throws UserNotFoundException, SubredditNotFoundException, SubredditMembershipNotFoundException {
        return new ResponseEntity<>(subredditService.leaveSubreddit(subredditId, principal.getUserId()), HttpStatus.OK);
    }

    @GetMapping("subreddits")
    public ResponseEntity<Page<SubredditSummaryResponse>> getAllSubreddits() {
        return new ResponseEntity<>(subredditService.getAllSubreddits(), HttpStatus.OK);
    }

    // Not in use at the moment
    @GetMapping("subreddits-<placeholder>")
    public ResponseEntity<Page<SubredditSummaryResponse>> getAllSubredditsAsCustomPageable(@RequestBody int page, @RequestBody int size) {
        return new ResponseEntity<>(subredditService.getAllSubredditsAsCustomPageable(page, size), HttpStatus.OK);
    }

    @GetMapping(value = "users/{userId}/subreddits")
    public ResponseEntity<List<SubredditLeftSideBarSummaryResponse>> getUserSubreddits(@PathVariable ObjectId userId)
            throws UserNotFoundException {
        return new ResponseEntity<>(subredditService.getUserSubreddits(userId), HttpStatus.OK);
    }

    @PutMapping(value = "users/{actorId}/subreddits/update-role")
    public ResponseEntity<SubredditMemberResponse> updateMemberRole(@PathVariable ObjectId actorId, @RequestBody SubredditMemberRequest request)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException, OwnershipTransferRequiredException {
        return new ResponseEntity<>(subredditMembershipService.updateMemberRole(actorId, request), HttpStatus.OK);
    }

    @PutMapping(value = "users/{currentOwnerId}/subreddits/transfer-ownership")
    public ResponseEntity<TransferOwnershipResponse> transferOwnership(@PathVariable ObjectId currentOwnerId, @RequestBody TransferOwnershipRequest request)
            throws SubredditMembershipNotFoundException, InsufficientPermissionsException {
        return new ResponseEntity<>(subredditMembershipService.transferOwnership(currentOwnerId, request), HttpStatus.OK);
    }
}
