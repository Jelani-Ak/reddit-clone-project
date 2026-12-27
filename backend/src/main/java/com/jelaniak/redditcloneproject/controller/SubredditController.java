package com.jelaniak.redditcloneproject.controller;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.DeleteSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.JoinSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.LeaveSubredditRequest;
import com.jelaniak.redditcloneproject.dto.response.JoinSubredditResponse;
import com.jelaniak.redditcloneproject.dto.response.LeaveSubredditResponse;
import com.jelaniak.redditcloneproject.dto.response.SubredditResponse;
import com.jelaniak.redditcloneproject.dto.response.SubredditSummaryResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMemberAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditMembershipNotFoundException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditNotFoundException;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.service.SubredditService;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/")
public class SubredditController {

    private final SubredditService subredditService;

    public SubredditController(SubredditService subredditService) {
        this.subredditService = subredditService;
    }

    @PostMapping(value = "subreddit")
    public ResponseEntity<ObjectId> createSubreddit(@RequestBody CreateSubredditRequest data)
            throws SubredditAlreadyExistsException, UserNotFoundException {
        return new ResponseEntity<>(subredditService.createSubreddit(data), HttpStatus.CREATED);
    }

    @DeleteMapping(value = "subreddits")
    public ResponseEntity<String> deleteSubreddit(@RequestBody DeleteSubredditRequest data)
            throws SubredditNotFoundException {
        return new ResponseEntity<>(subredditService.deleteSubreddit(data.subredditId(), data.userId()), HttpStatus.ACCEPTED);
    }

    @GetMapping("subreddits/{subredditId}")
    public ResponseEntity<SubredditResponse> getSubreddit(@PathVariable ObjectId subredditId)
            throws SubredditNotFoundException {
        return new ResponseEntity<>(subredditService.getSubreddit(subredditId), HttpStatus.OK);
    }

    @PostMapping("subreddits/{subredditId}/join")
    public ResponseEntity<JoinSubredditResponse> joinSubreddit(@PathVariable ObjectId subredditId, @RequestBody JoinSubredditRequest request)
            throws UserNotFoundException, SubredditNotFoundException, SubredditMemberAlreadyExistsException {
        return new ResponseEntity<>(subredditService.joinSubreddit(subredditId, request.userId()), HttpStatus.OK);
    }

    @PostMapping("subreddits/{subredditId}/leave")
    public ResponseEntity<LeaveSubredditResponse> leaveSubreddit(@PathVariable ObjectId subredditId, @RequestBody LeaveSubredditRequest request)
            throws UserNotFoundException, SubredditNotFoundException, SubredditMembershipNotFoundException {
        return new ResponseEntity<>(subredditService.leaveSubreddit(subredditId, request.userId()), HttpStatus.OK);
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
}
