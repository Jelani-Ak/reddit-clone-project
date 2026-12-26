package com.jelaniak.redditcloneproject.exception.subreddit;

public class SubRedditAlreadyExistsException extends Exception {
    public SubRedditAlreadyExistsException() {
    }

    public SubRedditAlreadyExistsException(String errorMessage) {
        super(errorMessage);
    }

    public SubRedditAlreadyExistsException(Throwable cause) {
        super(cause);
    }

    public SubRedditAlreadyExistsException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
