package com.jelaniak.redditcloneproject.model.subReddit;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Objects;

@Document(value = "Sub-Reddit")
public class SubReddit {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subRedditId;
    @Indexed(unique = true)
    private String subRedditName;
    private Media subRedditIcon;
    private Media subRedditBanner;
    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;
    private SubRedditSideBar subRedditSideBar;
    // subRedditMembers - To be queried;
    // subRedditModerators  - To be queried;
    // redditPosts -  - To be queried;
    //</editor-fold>

    public SubReddit() {}

    private SubReddit(Builder builder) {
        this.subRedditId = builder.subRedditId;
        this.subRedditName = builder.subRedditName;
        this.subRedditIcon = builder.subRedditIcon;
        this.subRedditBanner = builder.subRedditBanner;
        this.subRedditSideBar = builder.subRedditSideBar;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getSubRedditId() {
        return subRedditId;
    }

    public void setSubRedditId(ObjectId subRedditId) {
        this.subRedditId = subRedditId;
    }

    public String getSubRedditName() {
        return subRedditName;
    }

    public void setSubRedditName(String subRedditName) {
        this.subRedditName = subRedditName;
    }

    public Media getSubRedditIcon() {
        return subRedditIcon;
    }

    public void setSubRedditIcon(Media subRedditIcon) {
        this.subRedditIcon = subRedditIcon;
    }

    public Media getSubRedditBanner() {
        return subRedditBanner;
    }

    public void setSubRedditBanner(Media subRedditBanner) {
        this.subRedditBanner = subRedditBanner;
    }

    public LocalDateTime getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDateTime dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public SubRedditSideBar getSubRedditSideBar() {
        return subRedditSideBar;
    }

    public void setSubRedditSideBar(SubRedditSideBar subRedditSideBar) {
        this.subRedditSideBar = subRedditSideBar;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubReddit subReddit = (SubReddit) o;
        return subRedditId != null && subRedditId.equals(subReddit.subRedditId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(subRedditId);
    }

    @Override
    public String toString() {
        return "SubReddit{" +
                "subRedditId=" + subRedditId +
                ", subRedditName='" + subRedditName + '\'' +
                ", subRedditIcon=" + subRedditIcon +
                ", subRedditBanner=" + subRedditBanner +
                ", subRedditCreationDate=" + dateOfCreation +
                ", subRedditSideBar=" + subRedditSideBar +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId subRedditId;
        private String subRedditName;
        private Media subRedditIcon;
        private Media subRedditBanner;
        private SubRedditSideBar subRedditSideBar;

        public Builder subRedditId(ObjectId subRedditId) {
            this.subRedditId = subRedditId;
            return this;
        }

        public Builder subRedditName(String subRedditName) {
            this.subRedditName = subRedditName;
            return this;
        }

        public Builder subRedditIcon(Media subRedditIcon) {
            this.subRedditIcon = subRedditIcon;
            return this;
        }

        public Builder subRedditBanner(Media subRedditBanner) {
            this.subRedditBanner = subRedditBanner;
            return this;
        }

        public Builder subRedditSideBar(SubRedditSideBar subRedditSideBar) {
            this.subRedditSideBar = subRedditSideBar;
            return this;
        }

        public SubReddit build() {
            return new SubReddit(this);
        }
    }
}


