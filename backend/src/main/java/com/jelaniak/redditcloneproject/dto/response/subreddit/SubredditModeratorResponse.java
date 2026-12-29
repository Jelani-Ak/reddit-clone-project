package com.jelaniak.redditcloneproject.dto.response.subreddit;

import com.jelaniak.redditcloneproject.model.media.Media;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;

public record SubredditModeratorResponse(

        ObjectId userId,
        String displayName,
        SubredditRole subredditRole,
        Media userAvatar
) {}
