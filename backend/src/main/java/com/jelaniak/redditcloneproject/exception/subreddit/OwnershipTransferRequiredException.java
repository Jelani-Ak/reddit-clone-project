package com.jelaniak.redditcloneproject.exception.subreddit;

public class OwnershipTransferRequiredException extends Exception {
    public OwnershipTransferRequiredException() {
    }

    public OwnershipTransferRequiredException(String errorMessage) {
        super(errorMessage);
    }

    public OwnershipTransferRequiredException(Throwable cause) {
        super(cause);
    }

    public OwnershipTransferRequiredException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
