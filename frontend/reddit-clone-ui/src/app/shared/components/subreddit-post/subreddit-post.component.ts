import { Component, Input } from '@angular/core';
import { NavigationService } from 'app/core/services/navigation/navigation.service';
import { SubredditPostService } from 'app/core/services/subreddit-post/subreddit-post.service';
import { SubredditPost } from 'app/shared/models/subreddit/subreddit-post';

@Component({
  selector: 'app-subreddit-post',
  templateUrl: './subreddit-post.component.html',
  styleUrls: ['./subreddit-post.component.css'],
})
export class SubredditPostComponent {
  @Input('subreddit-post') public subredditPost!: SubredditPost;

  constructor(
    public redditPostService: SubredditPostService,
    private navigationService: NavigationService
  ) {}

  public isAcceptableImage(redditPostMediaType: string) {
    const isAcceptableImage = this.redditPostService.isAcceptableImage(redditPostMediaType);
    return isAcceptableImage;
  }

  public isAcceptableVideo(redditPostMediaType: string) {
    const isAcceptableVideo = this.redditPostService.isAcceptableVideo(redditPostMediaType);
    return isAcceptableVideo;
  }

  public viewPost(RedditPost: SubredditPost) {
    const queryParams = {
      subredditName: RedditPost.subredditName,
      subredditPostId: RedditPost.subredditPostId,
    };

    this.navigationService.navigate('subreddit-post', queryParams);
  }
}
