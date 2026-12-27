package com.jelaniak.redditcloneproject.model.subreddit;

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
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Document(value = "subreddit")
public class Subreddit {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId subredditId = new ObjectId();
    @Indexed(unique = true)
    private String subredditName;
    private String subredditDescription;
    private Media subredditIcon;
    private Media subredditBanner;
    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;
    private Set<SubredditFlair> subredditFlairs = new HashSet<>();
    // subredditMembers - To be queried;
    // subredditModerators  - To be queried;
    // redditPosts -  - To be queried;
    //</editor-fold>

    public Subreddit() {}

    private Subreddit(Builder builder) {
        this.subredditName = builder.subredditName;
        this.subredditDescription = builder.subredditDescription;
        this.subredditIcon = builder.subredditIcon;
        this.subredditBanner = builder.subredditBanner;

        this.subredditFlairs = builder.subredditFlairs == null
                ? new HashSet<>()
                : new HashSet<>(builder.subredditFlairs);
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getSubredditId() {
        return subredditId;
    }

    public String getSubredditName() {
        return subredditName;
    }

    public void setSubredditName(String subredditName) {
        this.subredditName = subredditName;
    }

    public String getSubredditDescription() {
        return subredditDescription;
    }

    public void setSubredditDescription(String subredditDescription) {
        this.subredditDescription = subredditDescription;
    }

    public Set<SubredditFlair> getSubredditFlairs() {
        return Collections.unmodifiableSet(subredditFlairs);
    }

    public void addSubredditFlair(SubredditFlair flair) {
        subredditFlairs.add(Objects.requireNonNull(flair));
    }

    public void removeSubredditFlair(SubredditFlair flair) {
        subredditFlairs.remove(flair);
    }

    public Media getSubredditIcon() {
        return subredditIcon;
    }

    public void setSubredditIcon(Media subredditIcon) {
        this.subredditIcon = subredditIcon;
    }

    public Media getSubredditBanner() {
        return subredditBanner;
    }

    public void setSubredditBanner(Media subredditBanner) {
        this.subredditBanner = subredditBanner;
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
        Subreddit subreddit = (Subreddit) o;
        return subredditId != null && subredditId.equals(subreddit.subredditId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(subredditId);
    }

    @Override
    public String toString() {
        return "Subreddit{" +
                "subredditId=" + subredditId +
                ", subredditName='" + subredditName + '\'' +
                ", subredditDescription='" + subredditDescription + '\'' +
                ", subredditIcon=" + subredditIcon +
                ", subredditBanner=" + subredditBanner +
                ", dateOfCreation=" + dateOfCreation +
                ", subredditFlairs=" + subredditFlairs +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private String subredditName;
        private String subredditDescription;
        private Media subredditIcon;
        private Media subredditBanner;
        private Set<SubredditFlair> subredditFlairs;

        public Builder subredditName(String subredditName) {
            this.subredditName = subredditName;
            return this;
        }

        public Builder subredditDescription(String subredditDescription) {
            this.subredditDescription = subredditDescription;
            return this;
        }

        public Builder subredditIcon(Media subredditIcon) {
            this.subredditIcon = subredditIcon;
            return this;
        }

        public Builder subredditBanner(Media subredditBanner) {
            this.subredditBanner = subredditBanner;
            return this;
        }

        public Builder subredditFlairs(Set<SubredditFlair> subredditFlairs) {
            this.subredditFlairs = subredditFlairs;
            return this;
        }

        public Subreddit build() {
            return new Subreddit(this);
        }
    }

    public static class SubredditFlair {

        //<editor-fold desc="Fields">
        @JsonSerialize(using = ToStringSerializer.class)
        private ObjectId flairId = new ObjectId();
        private String flairName;
        private Media flairIcon;
        private String flairColour;
        //</editor-fold>

        public SubredditFlair() {}

        private SubredditFlair(Builder builder) {
            this.flairName = builder.flairName;
            this.flairIcon = builder.flairIcon;
            this.flairColour = builder.flairColour;
        }

        //<editor-fold desc="Getters and Setters">
        public ObjectId getFlairId() {
            return flairId;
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
            SubredditFlair subredditFlair = (SubredditFlair) o;
            return flairId != null && flairId.equals(subredditFlair.flairId);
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
            private String flairName;
            private Media flairIcon;
            private String flairColour;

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

            public SubredditFlair build() {
                return new SubredditFlair(this);
            }
        }
    }
}


