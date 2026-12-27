package com.jelaniak.redditcloneproject.dto.response;

import org.bson.types.ObjectId;

public record JoinSubredditResponse(

        ObjectId subredditId,
        String subredditName,
        String message
) {}