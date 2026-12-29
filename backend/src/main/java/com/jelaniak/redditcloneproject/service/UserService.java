package com.jelaniak.redditcloneproject.service;

import com.jelaniak.redditcloneproject.exception.user.UserNotFoundException;
import com.jelaniak.redditcloneproject.model.user.User;
import com.jelaniak.redditcloneproject.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final UtilityService utilityService;

    public UserService(
            UserRepository userRepository,
            UtilityService utilityService) {
        this.userRepository = userRepository;
        this.utilityService = utilityService;
    }

    public User findByUserId(ObjectId userId) throws UserNotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User by Id: '" + userId + "' was not found"));

        return user;
    }

    public List<User> findAllByUserIds(Collection<ObjectId> userIds) {
        return userRepository.findAllByUserIdIn(userIds);
    }

    public boolean existsByUserId(ObjectId userId) {
        return userRepository.existsById(userId);
    }
}
