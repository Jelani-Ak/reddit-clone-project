package com.jelaniak.redditcloneproject.exception.subreddit;

public class SubredditMemberAlreadyExistsException extends Exception {
    public SubredditMemberAlreadyExistsException() {
    }

    public SubredditMemberAlreadyExistsException(String errorMessage) {
        super(errorMessage);
    }

    public SubredditMemberAlreadyExistsException(Throwable cause) {
        super(cause);
    }

    public SubredditMemberAlreadyExistsException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
