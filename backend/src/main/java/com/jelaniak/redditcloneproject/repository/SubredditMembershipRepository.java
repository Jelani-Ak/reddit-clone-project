package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.subreddit.SubredditMembership;
import com.jelaniak.redditcloneproject.model.subreddit.SubredditRole;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubredditMembershipRepository extends MongoRepository<SubredditMembership, ObjectId> {
    List<SubredditMembership> findAllUserMembershipsByUserId(ObjectId userId);

    List<SubredditMembership> findBySubredditId(ObjectId subredditId);

    List<SubredditMembership> findBySubredditIdAndSubredditRoleIn(
            ObjectId subredditId,
            Collection<SubredditRole> roles
    );

    Optional<SubredditMembership> findBySubredditIdAndUserId(ObjectId subredditId, ObjectId userId);

    boolean existsByUserIdAndSubredditId(ObjectId userId, ObjectId subredditId);

    boolean existsBySubredditIdAndUserIdAndSubredditRoleIn(
            ObjectId subredditId,
            ObjectId userId,
            Collection<SubredditRole> roles
    );

    long countBySubredditId(ObjectId subredditId);
}
