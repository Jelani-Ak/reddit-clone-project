package com.jelaniak.redditcloneproject.controller;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.DeleteSubredditRequest;
import com.jelaniak.redditcloneproject.dto.response.SubredditResponse;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditAlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.subreddit.SubredditNotFoundException;
import com.jelaniak.redditcloneproject.service.SubredditService;
import org.bson.types.ObjectId;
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

    @PostMapping(value = "sub-reddit")
    public ResponseEntity<ObjectId> createSubreddit(@RequestBody CreateSubredditRequest data) throws SubredditAlreadyExistsException {
        return new ResponseEntity<>(subredditService.createSubreddit(data), HttpStatus.CREATED);
    }

    @DeleteMapping(value = "sub-reddit")
    public ResponseEntity<String> deleteSubreddit(@RequestBody DeleteSubredditRequest data) throws SubredditNotFoundException {
        return new ResponseEntity<>(subredditService.deleteSubreddit(data.subredditId(), data.userId()), HttpStatus.OK);
    }

    @GetMapping("sub-reddit/{subredditId}")
    public ResponseEntity<SubredditResponse> getSubreddit(@PathVariable ObjectId subredditId) throws SubredditNotFoundException {
        return ResponseEntity.ok(subredditService.getSubreddit(subredditId));
    }
}
