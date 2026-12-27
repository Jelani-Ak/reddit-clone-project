package com.jelaniak.redditcloneproject.exception.subreddit;

public class InsufficientPermissionsException extends Exception {
    public InsufficientPermissionsException() {
    }

    public InsufficientPermissionsException(String errorMessage) {
        super(errorMessage);
    }

    public InsufficientPermissionsException(Throwable cause) {
        super(cause);
    }

    public InsufficientPermissionsException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
