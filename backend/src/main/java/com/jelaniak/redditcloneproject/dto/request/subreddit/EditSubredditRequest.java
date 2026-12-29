package com.jelaniak.redditcloneproject.dto.request.subreddit;

import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

public record EditSubredditRequest(

        ObjectId subredditId,
        String subredditName,
        Media subredditIcon,
        Media subredditBanner
) {}
