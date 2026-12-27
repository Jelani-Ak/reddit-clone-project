import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SubredditPostPageComponent } from './subreddit-post-page.component';

describe('RedditPostPageComponent', () => {
  let component: SubredditPostPageComponent;
  let fixture: ComponentFixture<SubredditPostPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SubredditPostPageComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SubredditPostPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
