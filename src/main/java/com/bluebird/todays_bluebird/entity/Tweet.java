package com.bluebird.todays_bluebird.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tweets") // DB에 생성될 테이블 이름
public class Tweet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 우리 DB에서 관리하는 번호

    @Column(unique = true)
    private String tweetId; // 트위터 자체의 고유 ID (중복 저장 방지용)

    private String content; // 트윗 본문

    private String authorName; // 작성자 이름

    private String authorUsername; // 작성자 핸들 (@username)

    private int retweetCount; // 리트윗 수

    private int likeCount; // 좋아요 수

    private LocalDateTime createdAt; // 트윗 작성 시간

    private LocalDateTime collectedAt; // 우리 시스템에 저장된 시간

    private String tweetUrl; // 실제 트윗으로 연결되는 풀 링크

    @PrePersist
    public void prePersist() {
        this.collectedAt = LocalDateTime.now();
        // 트위터(X) 주소 형식에 맞게 자동 생성
        if (this.authorUsername != null && this.tweetId != null) {
            this.tweetUrl = "https://x.com/" + this.authorUsername + "/status/" + this.tweetId;
        }
    }
}