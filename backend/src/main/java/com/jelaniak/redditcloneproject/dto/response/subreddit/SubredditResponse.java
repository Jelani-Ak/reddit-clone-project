package com.jelaniak.redditcloneproject.dto.response.subreddit;

import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.List;

public record SubredditResponse(

        ObjectId subredditId,
        String subredditName,
        String subredditDescription,
        Media subredditIcon,
        Media subredditBanner,
        LocalDateTime dateOfCreation,
        long memberCount,
        List<SubredditModeratorResponse> moderators
) {}