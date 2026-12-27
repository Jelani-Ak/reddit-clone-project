package com.jelaniak.redditcloneproject.dto.response;

import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

public record SubredditSummaryResponse(

        ObjectId subredditId,
        String subredditName,
        Media subredditIcon,
        Media subredditBanner
) {}
