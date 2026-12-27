import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { SubredditPostService } from 'app/core/services/subreddit-post/subreddit-post.service';
import { SubredditPost } from 'app/shared/models/subreddit/subreddit-post';

@Component({
  selector: 'app-subreddit-post-page',
  templateUrl: './subreddit-post-page.component.html',
  styleUrls: ['./subreddit-post-page.component.css'],
})
export class SubredditPostPageComponent implements OnInit {
  public subredditPost!: SubredditPost;

  constructor(
    private activatedRoute: ActivatedRoute,
    public redditPostService: SubredditPostService
  ) {}

  public ngOnInit(): void {
    this.activatedRoute.queryParams.subscribe((queryParams: Params) => {
      const foundRedditPost = this.redditPostService.redditPosts.find(
        (subredditPost) => subredditPost.subredditPostId == queryParams['subredditPostId']
      );

      if (foundRedditPost) this.subredditPost = foundRedditPost;
    });
  }

  public isAcceptableImage(redditPostMediaType: string) {
    const isAcceptableImage = this.redditPostService.isAcceptableImage(redditPostMediaType);
    return isAcceptableImage;
  }

  public isAcceptableVideo(redditPostMediaType: string) {
    const isAcceptableVideo = this.redditPostService.isAcceptableVideo(redditPostMediaType);
    return isAcceptableVideo;
  }
}
