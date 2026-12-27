package com.jelaniak.redditcloneproject.dto.response;

import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;

public record SubredditMemberResponse(

        ObjectId userId,
        SubredditRole requestedRole
) {}