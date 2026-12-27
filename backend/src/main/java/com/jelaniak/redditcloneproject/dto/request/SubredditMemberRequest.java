package com.jelaniak.redditcloneproject.dto.request;

import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;

public record SubredditMemberRequest(

        ObjectId subredditId,
        ObjectId targetUserId,
        SubredditRole targetRequestedRole
) {}