package com.jelaniak.redditcloneproject.model.subReddit;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

@CompoundIndex(
        name = "user_subreddit_unique",
        def = "{'userId': 1, 'subRedditId': 1}",
        unique = true
)
@Document(value = "Sub-Reddit-Membership")
public class SubRedditMembership {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId membershipId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId userId;

    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subRedditId;

    private SubRedditRole subRedditRole;
    //</editor-fold>

    public SubRedditMembership() {}

    private SubRedditMembership(Builder builder) {
        this.membershipId = builder.membershipId;
        this.userId = builder.userId;
        this.subRedditId = builder.subRedditId;
        this.subRedditRole = builder.subRedditRole;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(ObjectId membershipId) {
        this.membershipId = membershipId;
    }

    public ObjectId getUserId() {
        return userId;
    }

    public void setUserId(ObjectId userId) {
        this.userId = userId;
    }

    public ObjectId getSubRedditId() {
        return subRedditId;
    }

    public void setSubRedditId(ObjectId subRedditId) {
        this.subRedditId = subRedditId;
    }

    public SubRedditRole getSubRedditRole() {
        return subRedditRole;
    }

    public void setSubRedditRole(SubRedditRole subRedditRole) {
        this.subRedditRole = subRedditRole;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubRedditMembership subRedditMembership = (SubRedditMembership) o;
        return membershipId != null && membershipId.equals(subRedditMembership.membershipId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(membershipId);
    }

    @Override
    public String toString() {
        return "SubRedditMembership{" +
                "membershipId=" + membershipId +
                ", userId=" + userId +
                ", subRedditId=" + subRedditId +
                ", subRedditRole=" + subRedditRole +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId membershipId;
        private ObjectId userId;
        private ObjectId subRedditId;
        private SubRedditRole subRedditRole;

        public Builder membershipId(ObjectId membershipId) {
            this.membershipId = membershipId;
            return this;
        }

        public Builder userId(ObjectId userId) {
            this.userId = userId;
            return this;
        }

        public Builder subRedditId(ObjectId subRedditId) {
            this.subRedditId = subRedditId;
            return this;
        }

        public Builder subRedditRole(SubRedditRole subRedditRole) {
            this.subRedditRole = subRedditRole;
            return this;
        }

        public SubRedditMembership build() {
            return new SubRedditMembership(this);
        }
    }
}
