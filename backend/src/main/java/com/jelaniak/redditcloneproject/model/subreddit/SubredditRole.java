package com.jelaniak.redditcloneproject.model.subreddit;

import java.util.EnumSet;
import java.util.Set;

public enum SubredditRole {
    SUBREDDIT_USER,
    SUBREDDIT_MODERATOR,
    SUBREDDIT_ADMIN,
    SUBREDDIT_OWNER;

    public static final Set<SubredditRole> ROLES_BELOW_OWNER = EnumSet.of(
            SUBREDDIT_USER,
            SUBREDDIT_MODERATOR,
            SUBREDDIT_ADMIN
    );

    public static final Set<SubredditRole> MODERATOR_ROLES = EnumSet.of(
            SUBREDDIT_MODERATOR,
            SUBREDDIT_ADMIN,
            SUBREDDIT_OWNER
    );

    public static final Set<SubredditRole> ADMIN_ROLES = EnumSet.of(
            SUBREDDIT_ADMIN,
            SUBREDDIT_OWNER
    );

    public static Set<SubredditRole> rolesBelowOwner() {
        return ROLES_BELOW_OWNER;
    }

    public static Set<SubredditRole> moderatorRoles() {
        return MODERATOR_ROLES;
    }

    public static Set<SubredditRole> adminRoles() {
        return ADMIN_ROLES;
    }
}
