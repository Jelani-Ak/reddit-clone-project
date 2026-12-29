package com.jelaniak.redditcloneproject.exception.global;

import com.jelaniak.redditcloneproject.exception.subreddit.*;
import com.jelaniak.redditcloneproject.exception.user.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //<editor-fold desc="Permission Exceptions">
    @ExceptionHandler(InsufficientPermissionsException.class)
    public ResponseEntity<String> handleInsufficientPermissionsException(
            InsufficientPermissionsException exception) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(exception.getMessage());
    }

    @ExceptionHandler(OwnershipTransferRequiredException.class)
    public ResponseEntity<String> handleOwnershipTransferRequiredException(
            OwnershipTransferRequiredException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }
    //</editor-fold>

    //<editor-fold desc="Subreddit Exceptions">
    @ExceptionHandler(SubredditAlreadyExistsException.class)
    public ResponseEntity<String> handleSubredditAlreadyExistsException(
            SubredditAlreadyExistsException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(SubredditMemberAlreadyExistsException.class)
    public ResponseEntity<String> handleSubredditMemberAlreadyExistsException(
            SubredditMemberAlreadyExistsException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(SubredditMembershipNotFoundException.class)
    public ResponseEntity<String> handleSubredditMembershipNotFoundException(
            SubredditMembershipNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    @ExceptionHandler(SubredditNotFoundException.class)
    public ResponseEntity<String> handleSubredditNotFoundException(
            SubredditNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }
    //</editor-fold>

    //<editor-fold desc="User Exceptions">
    @ExceptionHandler(EmailAlreadyConfirmedException.class)
    public ResponseEntity<String> handleEmailAlreadyConfirmedException(
            EmailAlreadyConfirmedException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<String> handleEmailAlreadyExistsException(
            EmailAlreadyExistsException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<String> handleEmailNotFoundException(
            EmailNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> handleUserAlreadyExistsException(
            UserAlreadyExistsException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFoundException(
            UserNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }
    //</editor-fold>
}