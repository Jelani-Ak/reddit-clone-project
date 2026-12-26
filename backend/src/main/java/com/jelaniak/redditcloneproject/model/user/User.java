package com.jelaniak.redditcloneproject.model.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.jelaniak.redditcloneproject.model.role.GlobalRole;
import com.jelaniak.redditcloneproject.model.media.Media;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.*;

@Document(value = "User")
public class User {

    //<editor-fold desc="Fields">
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId userId;
    @Indexed(unique = true)
    private String username;
    private String password;
    @Indexed(unique = true)
    private String email;
    private String displayName;
    private String profileAboutText;
    private String profileLocation;
    private GlobalRole globalRole;
    private List<String> profileSocialLinks;

    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOfCreation;

    private Media userAvatar;
    private Media userBanner;

    // TODO: In the frontend, do a filter on:
    //  - Liked reddit posts/comments
    //  - Disliked reddit posts/comments
    //  - Saved reddit posts/comments
    //  - hidden reddit posts/comments

    // usersYouFollow - To be queried;
    // redditPosts - To be queried;
    // Actioned meaning, liked, disliked, saved, hidden etc
    // actionedRedditPosts - To be queried;
    // actionedComments - To be queried;

    private boolean verified;
    private boolean locked;
    private boolean enabled;
    //</editor-fold>

    public User () {}

    private User(Builder builder) {
        this.userId = builder.userId;
        this.username = builder.username;
        this.password = builder.password;
        this.email = builder.email;
        this.displayName = builder.displayName;
        this.profileAboutText = builder.profileAboutText;
        this.profileLocation = builder.profileLocation;
        this.userAvatar = builder.userAvatar;
        this.userBanner = builder.userBanner;

        this.globalRole = GlobalRole.USER;

        this.profileSocialLinks = builder.profileSocialLinks == null
                ? new ArrayList<>()
                : new ArrayList<>(builder.profileSocialLinks);

        verified = false;
        locked = false;
        enabled = true;
    }

    //<editor-fold desc="Getters and Setters">
    public ObjectId getUserId() {
        return userId;
    }

    public void setUserId(ObjectId userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getProfileAboutText() {
        return profileAboutText;
    }

    public void setProfileAboutText(String profileAboutText) {
        this.profileAboutText = profileAboutText;
    }

    public String getProfileLocation() {
        return profileLocation;
    }

    public void setProfileLocation(String profileLocation) {
        this.profileLocation = profileLocation;
    }

    public List<String> getProfileSocialLinks() {
        return profileSocialLinks;
    }

    public void setProfileSocialLinks(List<String> profileSocialLinks) {
        this.profileSocialLinks = profileSocialLinks;
    }

    public GlobalRole getGlobalRole() {
        return globalRole;
    }

    public void setGlobalRole(GlobalRole globalRole) {
        this.globalRole = globalRole;
    }

    public LocalDateTime getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDateTime dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public Media getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(Media userAvatar) {
        this.userAvatar = userAvatar;
    }

    public Media getUserBanner() {
        return userBanner;
    }

    public void setUserBanner(Media userBanner) {
        this.userBanner = userBanner;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return  userId != null && userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(userId);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", displayName='" + displayName + '\'' +
                ", profileAboutText='" + profileAboutText + '\'' +
                ", profileLocation='" + profileLocation + '\'' +
                ", globalRole=" + globalRole +
                ", profileSocialLinks=" + profileSocialLinks +
                ", dateOfCreation=" + dateOfCreation +
                ", userAvatar=" + userAvatar +
                ", userBanner=" + userBanner +
                ", verified=" + verified +
                ", locked=" + locked +
                ", enabled=" + enabled +
                '}';
    }
    //</editor-fold>

    public static class Builder {
        private ObjectId userId;
        private String username;
        private String password;
        private String email;
        private String displayName;
        private String profileAboutText;
        private String profileLocation;
        private List<String> profileSocialLinks;

        private Media userAvatar;
        private Media userBanner;

        // usersYouFollow - To be queried;
        // redditPosts - To be queried;
        // Actioned meaning, liked, disliked, saved, hidden etc
        // actionedRedditPosts - To be queried;
        // actionedComments - To be queried;

        public Builder userId(ObjectId userId) {
            this.userId = userId;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public Builder profileAboutText(String profileAboutText) {
            this.profileAboutText = profileAboutText;
            return this;
        }

        public Builder profileLocation(String profileLocation) {
            this.profileLocation = profileLocation;
            return this;
        }

        public Builder profileSocialLinks(List<String> profileSocialLinks) {
            this.profileSocialLinks = profileSocialLinks;
            return this;
        }

        public Builder userAvatar(Media userAvatar) {
            this.userAvatar = userAvatar;
            return this;
        }

        public Builder userBanner(Media userBanner) {
            this.userBanner = userBanner;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
