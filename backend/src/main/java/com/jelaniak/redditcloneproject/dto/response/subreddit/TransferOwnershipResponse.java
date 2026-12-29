package com.jelaniak.redditcloneproject.dto.response.subreddit;

import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;

public record TransferOwnershipResponse(

        ObjectId subredditId,
        ObjectId newOwnerId,
        SubredditRole requestedRole,
        String message
) {}
