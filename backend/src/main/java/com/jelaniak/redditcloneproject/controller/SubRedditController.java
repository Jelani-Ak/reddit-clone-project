package com.jelaniak.redditcloneproject.controller;

import com.jelaniak.redditcloneproject.dto.request.CreateSubredditRequest;
import com.jelaniak.redditcloneproject.dto.request.DeleteSubredditRequest;
import com.jelaniak.redditcloneproject.exception.subreddit.SubRedditNotFoundException;
import com.jelaniak.redditcloneproject.service.SubRedditService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/")
public class SubRedditController {

    private final SubRedditService subRedditService;

    public SubRedditController(SubRedditService subRedditService) {
        this.subRedditService = subRedditService;
    }

    @PostMapping(value = "sub-reddit")
    public ResponseEntity<ObjectId> createSubreddit(@RequestBody CreateSubredditRequest data) {
        return new ResponseEntity<>(subRedditService.createSubReddit(data), HttpStatus.CREATED);
    }

    @DeleteMapping(value = "sub-reddit/:subredditId")
    public ResponseEntity<String> deleteSubreddit(@RequestBody DeleteSubredditRequest data) throws SubRedditNotFoundException {
        return new ResponseEntity<>(subRedditService.deleteSubreddit(data.subredditId(), data.userId()), HttpStatus.OK);
    }
}
