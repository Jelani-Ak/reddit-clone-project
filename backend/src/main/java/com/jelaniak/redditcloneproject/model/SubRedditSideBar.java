package com.jelaniak.redditcloneproject.model;

import java.util.HashSet;
import java.util.Set;

public class SubRedditSideBar {

    //<editor-fold desc="Fields">
    private String subRedditDescription;
    private Set<RedditFlair> redditFlairs;
    //</editor-fold>

    public SubRedditSideBar() {}

    private SubRedditSideBar(Builder builder) {
        this.subRedditDescription = builder.subRedditDescription;
        this.redditFlairs = new HashSet<>();
    }

    //<editor-fold desc="Getters and Setters">
    public String getSubRedditDescription() {
        return subRedditDescription;
    }

    public void setSubRedditDescription(String subRedditDescription) {
        this.subRedditDescription = subRedditDescription;
    }

    public Set<RedditFlair> getRedditFlairs() {
        return redditFlairs;
    }

    public void setRedditFlairs(Set<RedditFlair> redditFlairs) {
        this.redditFlairs = redditFlairs;
    }

    @Override
    public String toString() {
        return "SubRedditSideBar{" +
                "subRedditDescription='" + subRedditDescription + '\'' +
                ", redditFlair=" + redditFlairs +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private String subRedditDescription;

        public Builder subRedditDescription(String subRedditDescription) {
            this.subRedditDescription = subRedditDescription;
            return this;
        }

        public SubRedditSideBar build() {
            return new SubRedditSideBar(this);
        }
    }
}
