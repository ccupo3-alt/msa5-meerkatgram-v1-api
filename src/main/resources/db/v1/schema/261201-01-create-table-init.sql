CREATE TABLE IF NOT EXISTS  users(
     `id`            BIGINT          PRIMARY KEY AUTO_INCREMENT,
     `email`         VARCHAR(100)    NOT NULL,
     `password`      VARCHAR(255)    NOT NULL,
     `nickname`      VARCHAR(20)     CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
     `provider`      VARCHAR(10)     NOT NULL DEFAULT 'NONE', # 유저의 권한
     `role`          VARCHAR(10)     NOT NULL DEFAULT 'NORMAL',
     `profile`       VARCHAR(255)    NOT NULL,
     `refresh_token` VARCHAR(500)    CHARACTER SET utf8mb4 COLLATE utf8mb4_bin,
     # 토큰을 엑세스와 리프레시 두 가지를 쓸 건데 쉽게 놀이공원 입장권으로 예시를 들자면 엑세스는 입장 팔찌 같은 느낌, 리프레시는 연간회원권 같은 느낌
     `is_withdraw`   BOOLEAN         NOT NULL DEFAULT FALSE, # 'FALSE'로 입력하면 값이 있다고 인식 되어 TRUE가 됨
     `withdrawn_at`  DATETIME        ,
     `created_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
     `updated_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
     `deleted_at`    DATETIME        ,

     CONSTRAINT `uk_users_email` UNIQUE (`email`),
     CONSTRAINT `uk_users_nickname` UNIQUE (`nickname`)
);

CREATE TABLE IF NOT EXISTS `posts` (
       `id`            BIGINT          PRIMARY KEY AUTO_INCREMENT,
       `user_id`       BIGINT          NOT NULL,
       `content`       VARCHAR(200)    NOT NULL,
       `image`         VARCHAR(200)    NOT NULL,
       `created_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
       `updated_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
       `deleted_at`    DATETIME        ,

       INDEX `idx_posts_created_at_id` (`created_at`, `id`) # 복합 컬럼으로 인덱스 부여 가능 : created_at 기준으로 1차 정렬, id 기준으로 2차 정력
);

CREATE TABLE IF NOT EXISTS `comments` (
      `id`            BIGINT          PRIMARY KEY AUTO_INCREMENT,
      `post_id`       BIGINT          NOT NULL,
      `user_id`       BIGINT          NOT NULL,
      `content`       VARCHAR(100)    NOT NULL,
      `created_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
      `updated_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
      `deleted_at`    DATETIME        ,

      INDEX `idx_comments_post_id_created_at_id` (`post_id`, `created_at`, `id`)
);

CREATE TABLE IF NOT EXISTS `likes` (
       `id`            BIGINT          PRIMARY KEY AUTO_INCREMENT,
       `post_id`       BIGINT          NOT NULL,
       `user_id`       BIGINT          NOT NULL,
       `is_liked`      BOOLEAN         NOT NULL DEFAULT TRUE,
       `created_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
       `updated_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
       `deleted_at`    DATETIME        ,

       CONSTRAINT `uk_likes_post_id_user_id` UNIQUE (`post_id`, `user_id`)
);
