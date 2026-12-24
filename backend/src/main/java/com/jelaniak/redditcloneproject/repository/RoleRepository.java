package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.SubRedditRole;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends MongoRepository<SubRedditRole, ObjectId> {
    Optional<SubRedditRole> findByRole(SubRedditRole role);
}
