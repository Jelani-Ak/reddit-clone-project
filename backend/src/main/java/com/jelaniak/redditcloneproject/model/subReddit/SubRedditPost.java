package com.jelaniak.redditcloneproject.model.subReddit;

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

@Document(value = "Sub-Reddit-Post")
public class SubRedditPost {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId redditPostId;
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId authorId;
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subRedditId;
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subRedditFlairId;

    private String authorName;
    private String subRedditName;
    private Media media;
    private String content;
    private int likes;
    private int dislikes;

    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;

    // comments - To be queried;
    //</editor-fold>

    public SubRedditPost() {}

    private SubRedditPost(Builder builder) {
        this.redditPostId = builder.redditPostId;
        this.authorId = builder.authorId;
        this.subRedditId = builder.subRedditId;
        this.subRedditFlairId = builder.subRedditFlairId;
        this.authorName = builder.authorName;
        this.subRedditName = builder.subRedditName;
        this.media = builder.media;
        this.content = builder.content;
        this.likes = 0;
        this.dislikes = 0;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getRedditPostId() {
        return redditPostId;
    }

    public void setRedditPostId(ObjectId redditPostId) {
        this.redditPostId = redditPostId;
    }

    public ObjectId getAuthorId() {
        return authorId;
    }

    public void setAuthorId(ObjectId authorId) {
        this.authorId = authorId;
    }

    public ObjectId getSubRedditId() {
        return subRedditId;
    }

    public void setSubRedditId(ObjectId subRedditId) {
        this.subRedditId = subRedditId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getSubRedditName() {
        return subRedditName;
    }

    public void setSubRedditName(String subRedditName) {
        this.subRedditName = subRedditName;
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

    public ObjectId getSubRedditFlairId() {
        return subRedditFlairId;
    }

    public void setSubRedditFlairId(ObjectId subRedditFlairId) {
        this.subRedditFlairId = subRedditFlairId;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public int getDislikes() {
        return dislikes;
    }

    public void setDislikes(int dislikes) {
        this.dislikes = dislikes;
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
        SubRedditPost subRedditPost = (SubRedditPost) o;
        return redditPostId != null && redditPostId.equals(subRedditPost.redditPostId);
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
                ", subRedditId=" + subRedditId +
                ", subRedditFlairId=" + subRedditFlairId +
                ", authorName='" + authorName + '\'' +
                ", subRedditName='" + subRedditName + '\'' +
                ", media=" + media +
                ", content='" + content + '\'' +
                ", likes=" + likes +
                ", dislikes=" + dislikes +
                ", dateOfCreation=" + dateOfCreation +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId redditPostId;
        private ObjectId authorId;
        private ObjectId subRedditId;
        private ObjectId subRedditFlairId;
        private String authorName;
        private String subRedditName;
        private Media media;
        private String content;

        public Builder redditPostId(ObjectId redditPostId) {
            this.redditPostId = redditPostId;
            return this;
        }

        public Builder authorId(ObjectId authorId) {
            this.authorId = authorId;
            return this;
        }

        public Builder subRedditId(ObjectId subRedditId) {
            this.subRedditId = subRedditId;
            return this;
        }

        public Builder authorName(String authorName) {
            this.authorName = authorName;
            return this;
        }

        public Builder subRedditName(String subRedditName) {
            this.subRedditName = subRedditName;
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

        public Builder subRedditFlairId(ObjectId subRedditFlairId) {
            this.subRedditFlairId = subRedditFlairId;
            return this;
        }

        public SubRedditPost build() {
            return new SubRedditPost(this);
        }
    }
}

