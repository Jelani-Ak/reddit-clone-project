import { Media } from '../media/media';

export type SubredditFlair = {
  flairName: string;
  flairIcon: Media | undefined;
  flairColour: string;
};
