package com.jelaniak.redditcloneproject.dto.response;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

import java.util.List;

public record SubredditResponse(

        @JsonSerialize(using = ToStringSerializer.class)
        ObjectId subredditId,
        String subredditName,
        Media subredditIcon,
        Media subredditBanner,
        List<ObjectId> members,
        List<ObjectId> moderators
) {
}