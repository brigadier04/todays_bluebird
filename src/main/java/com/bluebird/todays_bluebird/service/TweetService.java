package com.bluebird.todays_bluebird.service;

import com.bluebird.todays_bluebird.repository.TweetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TweetService {
    private final TweetRepository tweetRepository;

    public TweetService(TweetRepository tweetRepository) {
        this.tweetRepository = tweetRepository;
    }

    // 3교시에 여기에 "트윗 가져와서 저장하기" 로직을 넣을 거예요!
}