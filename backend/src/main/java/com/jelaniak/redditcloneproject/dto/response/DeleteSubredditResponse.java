package com.jelaniak.redditcloneproject.dto.response;

import org.bson.types.ObjectId;

public record DeleteSubredditResponse(

        ObjectId subredditId,
        String subredditName,
        String message
) {}