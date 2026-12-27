package com.jelaniak.redditcloneproject.exception.subreddit;

public class SubredditMembershipNotFoundException extends Exception {
    public SubredditMembershipNotFoundException() {
    }

    public SubredditMembershipNotFoundException(String errorMessage) {
        super(errorMessage);
    }

    public SubredditMembershipNotFoundException(Throwable cause) {
        super(cause);
    }

    public SubredditMembershipNotFoundException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }

}
