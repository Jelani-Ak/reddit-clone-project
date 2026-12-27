package com.jelaniak.redditcloneproject.dto.response;

import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

import java.util.List;

public record SubredditResponse(

        ObjectId subredditId,
        String subredditName,
        Media subredditIcon,
        Media subredditBanner,
        List<ObjectId> members,
        List<ObjectId> moderators
) {}