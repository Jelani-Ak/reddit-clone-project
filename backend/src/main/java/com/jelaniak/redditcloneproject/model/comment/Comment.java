
package com.jelaniak.redditcloneproject.model.comment;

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

@Document(value = "Sub-Reddit-Comment")
public class Comment {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId commentId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId parentPostId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId parentCommentId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId userId;

    private Media media;
    private String content;

    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;
    //</editor-fold>

    public Comment() {}

    private Comment(Builder builder) {
        this.commentId = builder.commentId;
        this.parentPostId = builder.parentPostId;
        this.parentCommentId = builder.parentCommentId;
        this.userId = builder.userId;
        this.media = builder.media;
        this.content = builder.content;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getCommentId() {
        return commentId;
    }

    public void setCommentId(ObjectId commentId) {
        this.commentId = commentId;
    }

    public ObjectId getParentPostId() {
        return parentPostId;
    }

    public void setParentPostId(ObjectId parentPostId) {
        this.parentPostId = parentPostId;
    }

    public ObjectId getParentCommentId() {
        return parentCommentId;
    }

    public void setParentCommentId(ObjectId parentCommentId) {
        this.parentCommentId = parentCommentId;
    }

    public ObjectId getUserId() {
        return userId;
    }

    public void setUserId(ObjectId userId) {
        this.userId = userId;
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
        Comment comment = (Comment) o;
        return commentId != null && commentId.equals(comment.commentId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(commentId);
    }

    @Override
    public String toString() {
        return "Comment{" +
                "dateOfCreation=" + dateOfCreation +
                ", parentCommentId=" + parentCommentId +
                ", commentId=" + commentId +
                ", userId=" + userId +
                ", media=" + media +
                ", content='" + content + '\'' +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId commentId;
        private ObjectId parentPostId;
        private ObjectId parentCommentId;
        private ObjectId userId;
        private Media media;
        private String content;

        public Builder commentId(ObjectId commentId) {
            this.commentId = commentId;
            return this;
        }

        public Builder parentPostId(ObjectId parentPostId) {
            this.parentPostId = parentPostId;
            return this;
        }

        public Builder parentCommentId(ObjectId parentCommentId) {
            this.parentCommentId = parentCommentId;
            return this;
        }

        public Builder userId(ObjectId userId) {
            this.userId = userId;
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

        public Comment build() {
            return new Comment(this);
        }
    }
}
