package com.meerkatgram.v1.domain.post.entity;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
// 내가 선언한 필드들을 획득할 수 있는 게터메소드를 자동으로 생성할 수 있는 어노테이션
public class Post {
    private Long id;
    private Long userId;
    private String content;
    private String image;
    private LocalDateTime createdAt; // 시, 분, 초까지 제공
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
}
