CREATE TABLE users(
    `id`            BIGINT          PRIMARY KEY AUTO_INCREMENT,
    `email`         VARCHAR(100)    NOT NULL,
    `password`      VARCHAR(255)    NOT NULL,
    `nickname`      VARCHAR(20)     CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
    `provider`      VARCHAR(10)     NOT NULL DEFAULT 'NONE',
    `role`          VARCHAR(10)     NOT NULL DEFAULT 'NORMAL', # 유저의 권한
    `profile`       VARCHAR(255)    NOT NULL,
    `refresh_token` VARCHAR(500)    CHARACTER SET utf8mb4 COLLATE utf8mb4_bin,
    # 토큰을 엑세스와 리프레시 두 가지를 쓸 건데 쉽게 놀이공원 입장권으로 예시를 들자면 엑세스는 입장 팔찌 같은 느낌, 리프레시는 연간회원권 같은 느낌
    `is_withdraw`   BOOLEAN         NOT NULL DEFAULT FALSE, # 'FALSE'로 입력하면 값이 있다고 인식 되어 TRUE가 됨
    `withdrawn_at`  DATETIME,
    `created_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `deleted_at`    DATETIME,

    CONSTRAINT `uk_users_email` UNIQUE (`email`),
    CONSTRAINT `uk_users_nickname` UNIQUE (`nickname`)

);

CREATE TABLE