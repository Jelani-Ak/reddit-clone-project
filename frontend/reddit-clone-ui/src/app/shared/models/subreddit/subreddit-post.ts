import { Comment } from '../comment/comment';
import { Media } from '../media/media';
import { SubredditFlair } from './subreddit-flair';

export type SubredditPost = {
  subredditPostId: string;
  authorId: string;
  authorName: string;
  subredditName: string;
  media: Media | undefined;
  title: string;
  content: string;
  subredditPostFlair: SubredditFlair;
  likes: number;
  dislikes: number;
  dateOfCreation: Date;
  comments: Comment[];
};
