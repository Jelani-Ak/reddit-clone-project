package com.jelaniak.redditcloneproject.model.subReddit;

import java.util.HashSet;
import java.util.Set;

public class SubRedditSideBar {

    //<editor-fold desc="Fields">
    private String subRedditDescription;
    private Set<SubRedditFlair> subRedditFlairs;
    //</editor-fold>

    public SubRedditSideBar() {}

    private SubRedditSideBar(Builder builder) {
        this.subRedditDescription = builder.subRedditDescription;
        this.subRedditFlairs = new HashSet<>();
    }

    //<editor-fold desc="Getters and Setters">
    public String getSubRedditDescription() {
        return subRedditDescription;
    }

    public void setSubRedditDescription(String subRedditDescription) {
        this.subRedditDescription = subRedditDescription;
    }

    public Set<SubRedditFlair> getRedditFlairs() {
        return subRedditFlairs;
    }

    public void setRedditFlairs(Set<SubRedditFlair> subRedditFlairs) {
        this.subRedditFlairs = subRedditFlairs;
    }

    @Override
    public String toString() {
        return "SubRedditSideBar{" +
                "subRedditDescription='" + subRedditDescription + '\'' +
                ", redditFlair=" + subRedditFlairs +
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
