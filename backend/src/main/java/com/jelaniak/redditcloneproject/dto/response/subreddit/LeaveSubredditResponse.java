package com.jelaniak.redditcloneproject.dto.response.subreddit;

import org.bson.types.ObjectId;

public record LeaveSubredditResponse(

        ObjectId subredditId,
        String subredditName,
        String message
) {}