package com.jelaniak.redditcloneproject.dto.request.subreddit;

import org.bson.types.ObjectId;

public record DeleteSubredditRequest(

        ObjectId subredditId,
        ObjectId userId
) {}
