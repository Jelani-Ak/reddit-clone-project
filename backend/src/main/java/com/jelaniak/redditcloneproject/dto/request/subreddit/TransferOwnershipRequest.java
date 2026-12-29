package com.jelaniak.redditcloneproject.dto.request.subreddit;

import org.bson.types.ObjectId;

public record TransferOwnershipRequest(

        ObjectId subredditId,
        ObjectId newOwnerId
) {}
