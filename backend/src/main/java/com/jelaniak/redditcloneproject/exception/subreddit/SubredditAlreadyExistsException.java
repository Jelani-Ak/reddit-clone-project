package com.jelaniak.redditcloneproject.exception.subreddit;

public class SubredditAlreadyExistsException extends Exception {
    public SubredditAlreadyExistsException() {
    }

    public SubredditAlreadyExistsException(String errorMessage) {
        super(errorMessage);
    }

    public SubredditAlreadyExistsException(Throwable cause) {
        super(cause);
    }

    public SubredditAlreadyExistsException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
