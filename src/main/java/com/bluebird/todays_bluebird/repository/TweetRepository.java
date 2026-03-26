package com.bluebird.todays_bluebird.repository;

import com.bluebird.todays_bluebird.entity.Tweet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    // 트윗 ID로 이미 저장된 트윗인지 확인하는 용도 (중복 방지)
    Optional<Tweet> findByTweetId(String tweetId);

    // 리트윗 많은 순으로 상위 20개 가져오기
    List<Tweet> findTop20ByOrderByRetweetCountDesc();
}