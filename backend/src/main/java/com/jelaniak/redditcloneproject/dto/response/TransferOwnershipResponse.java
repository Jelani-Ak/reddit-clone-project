package com.jelaniak.redditcloneproject.dto.response;

import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;

public record TransferOwnershipResponse(

        ObjectId subredditId,
        ObjectId newOwnerId,
        SubredditRole requestedRole,
        String message
) {}
