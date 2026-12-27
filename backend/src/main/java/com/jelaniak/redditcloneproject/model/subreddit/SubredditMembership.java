package com.jelaniak.redditcloneproject.model.subreddit;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Objects;

@CompoundIndex(
        name = "user_subreddit_unique",
        def = "{'userId': 1, 'subredditId': 1}",
        unique = true
)
@Document(value = "subreddit-membership")
public class SubredditMembership {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId membershipId = new ObjectId();

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId userId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subredditId;

    private SubredditRole subredditRole;

    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateJoined;
    //</editor-fold>

    public SubredditMembership() {}

    private SubredditMembership(Builder builder) {
        this.userId = builder.userId;
        this.subredditId = builder.subredditId;
        this.subredditRole = Objects.requireNonNull(
                builder.subredditRole,
                "subredditRole cannot be null"
        );
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getMembershipId() {
        return membershipId;
    }

    public ObjectId getUserId() {
        return userId;
    }

    public ObjectId getSubredditId() {
        return subredditId;
    }

    public void setSubredditId(ObjectId subredditId) {
        this.subredditId = subredditId;
    }

    public SubredditRole getSubredditRole() {
        return subredditRole;
    }

    public void setSubredditRole(SubredditRole subredditRole) {
        this.subredditRole = subredditRole;
    }

    public LocalDateTime getDateJoined() {
        return dateJoined;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubredditMembership subredditMembership = (SubredditMembership) o;
        return membershipId != null && membershipId.equals(subredditMembership.membershipId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(membershipId);
    }

    @Override
    public String toString() {
        return "SubredditMembership{" +
                "membershipId=" + membershipId +
                ", userId=" + userId +
                ", subredditId=" + subredditId +
                ", subredditRole=" + subredditRole +
                ", dateJoined=" + dateJoined +
                '}';
    }
//</editor-fold>

    public static class Builder {
        private ObjectId userId;
        private ObjectId subredditId;
        private SubredditRole subredditRole;

        public Builder userId(ObjectId userId) {
            this.userId = userId;
            return this;
        }

        public Builder subredditId(ObjectId subredditId) {
            this.subredditId = subredditId;
            return this;
        }

        public Builder subredditRole(SubredditRole subredditRole) {
            this.subredditRole = subredditRole;
            return this;
        }

        public SubredditMembership build() {
            Objects.requireNonNull(subredditRole, "subredditRole cannot be null");

            return new SubredditMembership(this);
        }
    }
}
