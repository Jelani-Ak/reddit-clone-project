package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.dto.request.SignUpRequestDTO;
import com.jelaniak.redditcloneproject.exception.user.AlreadyExistsException;
import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.model.User;
import com.jelaniak.redditcloneproject.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final UtilityService utilityService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public UserService(
            UserRepository userRepository,
            UtilityService utilityService,
            BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.utilityService = utilityService;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public User findByUserId(ObjectId userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User by Id: '" + userId + "' was not found"));

        return user;
    }

    public void signUp(SignUpRequestDTO registerRequest) throws AlreadyExistsException {
        log.info("{} Creating new user, '{}'..", utilityService.getTimeNow(), registerRequest.username());

        checkUsernameAndEmailExists(registerRequest);
        createUser(registerRequest);

        log.info("{} User created successfully", utilityService.getTimeNow());
    }

    private void checkUsernameAndEmailExists(SignUpRequestDTO registerRequest) throws AlreadyExistsException {
        boolean userExists = userRepository.existsByUsername(registerRequest.username());
        boolean emailExists = userRepository.existsByEmail(registerRequest.email());

        if (userExists && emailExists) {
            String errorMessage = "Username '" + registerRequest.username() + "' and email '" + registerRequest.email() + "' are both already taken";
            log.error(errorMessage);

            throw new AlreadyExistsException(errorMessage);
        } else if (userExists) {
            String errorMessage = "Failed to create user. Username '" + registerRequest.username() + "' is already taken";
            log.error(errorMessage);

            throw new AlreadyExistsException(errorMessage);
        } else if (emailExists) {
            String errorMessage = "Failed to create user. Email '" + registerRequest.email() + "' is already taken";
            log.error(errorMessage);

            throw new AlreadyExistsException(errorMessage);
        }
    }

    private ObjectId createUser(SignUpRequestDTO signUpRequest) {
        User user = new User.Builder()
                .userId(new ObjectId())
                .username(signUpRequest.username())
                .password(bCryptPasswordEncoder.encode(signUpRequest.password()))
                .email(signUpRequest.email())
                .build();

        return userRepository.save(user).getUserId();
    }
}
