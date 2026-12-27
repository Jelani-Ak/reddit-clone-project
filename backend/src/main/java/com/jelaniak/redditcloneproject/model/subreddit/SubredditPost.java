package com.jelaniak.redditcloneproject.model.subreddit;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Objects;

@Document(value = "subreddit-post")
public class SubredditPost {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId redditPostId = new ObjectId();
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId authorId;
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subredditId;
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subredditFlairId;

    private String authorName;
    private String subredditName;
    private Media media;
    private String content;
    private int likes;
    private int dislikes;

    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;

    // comments - To be queried;
    //</editor-fold>

    public SubredditPost() {}

    private SubredditPost(Builder builder) {
        this.authorId = builder.authorId;
        this.subredditId = builder.subredditId;
        this.subredditFlairId = builder.subredditFlairId;
        this.authorName = builder.authorName;
        this.subredditName = builder.subredditName;
        this.media = builder.media;
        this.content = builder.content;
        this.likes = 0;
        this.dislikes = 0;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getRedditPostId() {
        return redditPostId;
    }

    public ObjectId getAuthorId() {
        return authorId;
    }

    public void setAuthorId(ObjectId authorId) {
        this.authorId = authorId;
    }

    public ObjectId getSubredditId() {
        return subredditId;
    }

    public void setSubredditId(ObjectId subredditId) {
        this.subredditId = subredditId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getSubredditName() {
        return subredditName;
    }

    public void setSubredditName(String subredditName) {
        this.subredditName = subredditName;
    }

    public Media getMedia() {
        return media;
    }

    public void setMedia(Media media) {
        this.media = media;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public ObjectId getSubredditFlairId() {
        return subredditFlairId;
    }

    public void setSubredditFlairId(ObjectId subredditFlairId) {
        this.subredditFlairId = subredditFlairId;
    }

    public int getLikes() {
        return likes;
    }

    public void incrementLikes() {
        likes++;
    }

    public void decrementLikes() {
        if (likes > 0) {
            likes--;
        }
    }

    public int getDislikes() {
        return dislikes;
    }

    public void incrementDislikes() {
        dislikes++;
    }

    public void decrementDislikes() {
        if (dislikes > 0) {
            dislikes--;
        }
    }

    public LocalDateTime getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDateTime dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubredditPost subredditPost = (SubredditPost) o;
        return redditPostId != null && redditPostId.equals(subredditPost.redditPostId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(redditPostId);
    }

    @Override
    public String toString() {
        return "RedditPost{" +
                "redditPostId=" + redditPostId +
                ", authorId=" + authorId +
                ", subredditId=" + subredditId +
                ", subredditFlairId=" + subredditFlairId +
                ", authorName='" + authorName + '\'' +
                ", subredditName='" + subredditName + '\'' +
                ", media=" + media +
                ", content='" + content + '\'' +
                ", likes=" + likes +
                ", dislikes=" + dislikes +
                ", dateOfCreation=" + dateOfCreation +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId authorId;
        private ObjectId subredditId;
        private ObjectId subredditFlairId;
        private String authorName;
        private String subredditName;
        private Media media;
        private String content;

        public Builder authorId(ObjectId authorId) {
            this.authorId = authorId;
            return this;
        }

        public Builder subredditId(ObjectId subredditId) {
            this.subredditId = subredditId;
            return this;
        }

        public Builder authorName(String authorName) {
            this.authorName = authorName;
            return this;
        }

        public Builder subredditName(String subredditName) {
            this.subredditName = subredditName;
            return this;
        }

        public Builder media(Media media) {
            this.media = media;
            return this;
        }

        public Builder content(String content) {
            this.content = content;
            return this;
        }

        public Builder subredditFlairId(ObjectId subredditFlairId) {
            this.subredditFlairId = subredditFlairId;
            return this;
        }

        public SubredditPost build() {
            return new SubredditPost(this);
        }
    }
}

