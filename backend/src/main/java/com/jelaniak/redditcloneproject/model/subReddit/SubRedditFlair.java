package com.jelaniak.redditcloneproject.model.subReddit;

import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;

import java.util.Objects;

public class SubRedditFlair {

    //<editor-fold desc="Fields">
    private ObjectId flairId;
    private String flairName;
    private Media flairIcon;
    private String flairColour;
    //</editor-fold>

    public SubRedditFlair() {}

    private SubRedditFlair(Builder builder) {
        this.flairId = builder.flairId;
        this.flairName = builder.flairName;
        this.flairIcon = builder.flairIcon;
        this.flairColour = builder.flairColour;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getFlairId() {
        return flairId;
    }

    public void setFlairId(ObjectId flairId) {
        this.flairId = flairId;
    }

    public String getFlairName() {
        return flairName;
    }

    public void setFlairName(String flairName) {
        this.flairName = flairName;
    }

    public Media getFlairIcon() {
        return flairIcon;
    }

    public void setFlairIcon(Media flairIcon) {
        this.flairIcon = flairIcon;
    }

    public String getFlairColour() {
        return flairColour;
    }

    public void setFlairColour(String flairColour) {
        this.flairColour = flairColour;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubRedditFlair subRedditFlair = (SubRedditFlair) o;
        return flairId != null && flairId.equals(subRedditFlair.flairId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(flairId);
    }

    @Override
    public String toString() {
        return "RedditFlair{" +
                "flairId=" + flairId +
                ", flairName='" + flairName + '\'' +
                ", flairIcon=" + flairIcon +
                ", flairColour='" + flairColour + '\'' +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId flairId;
        private String flairName;
        private Media flairIcon;
        private String flairColour;

        public Builder flairId(ObjectId flairId) {
            this.flairId = flairId;
            return this;
        }

        public Builder flairName(String flairName) {
            this.flairName = flairName;
            return this;
        }

        public Builder flairIcon(Media flairIcon) {
            this.flairIcon = flairIcon;
            return this;
        }

        public Builder flairColour(String flairColour) {
            this.flairColour = flairColour;
            return this;
        }

        public SubRedditFlair build() {
            return new SubRedditFlair(this);
        }
    }
}
