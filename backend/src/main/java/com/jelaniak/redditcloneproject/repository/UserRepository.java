package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.user.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    @Query("{ '_id': { $in: ?0 } }")
    List<User> findAllByUserIdIn(Collection<ObjectId> userIds);
}
