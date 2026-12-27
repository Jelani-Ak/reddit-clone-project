package com.jelaniak.redditcloneproject.exception.subreddit;

public class SubredditNotFoundException extends Exception {
    public SubredditNotFoundException() {
    }

    public SubredditNotFoundException(String errorMessage) {
        super(errorMessage);
    }

    public SubredditNotFoundException(Throwable cause) {
        super(cause);
    }

    public SubredditNotFoundException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }

}
