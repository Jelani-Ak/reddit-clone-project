package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.subReddit.SubRedditMembership;
import com.jelaniak.redditcloneproject.model.subReddit.SubRedditRole;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubRedditMembershipRepository extends MongoRepository<SubRedditMembership, ObjectId> {
    List<SubRedditMembership> findByUserId(ObjectId userId);

    List<SubRedditMembership> findBySubRedditId(ObjectId subRedditId);

    boolean existsBySubRedditIdAndUserIdAndSubRedditRoleIn(
            ObjectId subRedditId,
            ObjectId userId,
            Collection<SubRedditRole> roles
    );

    Optional<SubRedditMembership> findByUserIdAndSubRedditId(ObjectId userId, ObjectId subRedditId);
}
