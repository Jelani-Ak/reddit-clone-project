package com.jelaniak.redditcloneproject.dto.request.subreddit;

import org.bson.types.ObjectId;

public record CreateSubredditRequest(

        ObjectId userId,
        String subredditName,
        String subredditDescription
) {}
