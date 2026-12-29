package com.jelaniak.redditcloneproject.dto.response.subreddit;

import org.bson.types.ObjectId;

public record SubredditRuleResponse(

        ObjectId ruleId,
        String title,
        String description,
        int position
) {}