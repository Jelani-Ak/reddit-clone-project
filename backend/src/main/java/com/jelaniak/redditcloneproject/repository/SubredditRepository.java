package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubredditRepository extends MongoRepository<Subreddit, ObjectId> {

    boolean existsBySubredditName(String subredditName);

    boolean existsBySubredditId(ObjectId subredditId);
}
