package com.jelaniak.redditcloneproject.dto.response.subreddit;

import com.jelaniak.redditcloneproject.model.media.Media;
import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import org.bson.types.ObjectId;

public record SubredditLeftSideBarSummaryResponse(

        ObjectId subredditId,
        String subredditName,
        Media subredditIcon
) {
    public SubredditLeftSideBarSummaryResponse(Subreddit subreddit) {
        this(
                subreddit.getSubredditId(),
                subreddit.getSubredditName(),
                subreddit.getSubredditIcon()
        );
    }
}
