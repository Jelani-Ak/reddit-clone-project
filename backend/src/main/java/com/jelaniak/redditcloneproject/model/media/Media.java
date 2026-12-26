package com.jelaniak.redditcloneproject.model.media;

import java.util.Objects;

public class Media {

    //<editor-fold desc="Fields">
    private String mediaKey;
    private String mediaUrl;
    private MediaType mediaType;
    //</editor-fold>

    public Media() {}

    private Media(Builder builder) {
        this.mediaKey = builder.mediaKey;
        this.mediaUrl = builder.mediaUrl;
        this.mediaType = builder.mediaType;
    }

    //<editor-fold desc="Getters and Setters">
    public String getMediaKey() {
        return mediaKey;
    }

    public void setMediaKey(String mediaKey) {
        this.mediaKey = mediaKey;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Media media = (Media) o;
        return mediaKey != null && mediaKey.equals(media.mediaKey);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(mediaKey);
    }
    //</editor-fold>

    public enum MediaType {
        IMAGE,
        VIDEO
    }

    public static class Builder {
        private String mediaKey;
        private String mediaUrl;
        private MediaType mediaType;

        public Builder mediaKey(String mediaKey) {
            this.mediaKey = mediaKey;
            return this;
        }

        public Builder mediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }

        public Builder mediaType(MediaType mediaType) {
            this.mediaType = mediaType;
            return this;
        }

        public Media build() {
            return new Media(this);
        }
    }
}
