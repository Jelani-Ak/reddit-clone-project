package com.jelaniak.redditcloneproject.repository;

import com.jelaniak.redditcloneproject.model.subreddit.Subreddit;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface SubredditRepository extends MongoRepository<Subreddit, ObjectId> {

    boolean existsBySubredditName(String subredditName);

    boolean existsBySubredditId(ObjectId subredditId);

    List<Subreddit> findBySubredditIdIn(Collection<ObjectId> subredditIds);
}
