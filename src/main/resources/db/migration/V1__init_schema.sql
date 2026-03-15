-- ============================================================
-- V1__init_schema.sql
-- Finance Tracker Initial Schema
-- Optimized for millions of users with proper indexing
-- ============================================================


-- Users table
CREATE TABLE users (
                       id              BIGINT          NOT NULL AUTO_INCREMENT,
                       uuid            CHAR(36)        NOT NULL,
                       email           VARCHAR(255)    NOT NULL,
                       password_hash   VARCHAR(255)    NOT NULL,
                       full_name       VARCHAR(100)    NOT NULL,
                       phone           VARCHAR(20),
                       currency        VARCHAR(3)      NOT NULL DEFAULT 'USD',
                       timezone        VARCHAR(50)     NOT NULL DEFAULT 'UTC',
                       role            VARCHAR(20)     NOT NULL DEFAULT 'ROLE_USER',
                       is_active       TINYINT(1)      NOT NULL DEFAULT 1,
                       is_verified     TINYINT(1)      NOT NULL DEFAULT 0,
                       created_at      DATETIME(3)     NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
                       updated_at      DATETIME(3)     NOT NULL DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3),
                       version         BIGINT          NOT NULL DEFAULT 0,   -- Optimistic locking
                       PRIMARY KEY (id),
                       UNIQUE KEY uq_users_uuid    (uuid),
                       UNIQUE KEY uq_users_email   (email),
                       INDEX idx_users_active      (is_active),
                       INDEX idx_users_created_at  (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


-- Refresh tokens
CREATE TABLE refresh_tokens (
                                id          BIGINT          NOT NULL AUTO_INCREMENT,
                                user_id     BIGINT          NOT NULL,
                                token       VARCHAR(512)    NOT NULL,
                                expires_at  DATETIME(3)     NOT NULL,
                                revoked     TINYINT(1)      NOT NULL DEFAULT 0,
                                created_at  DATETIME(3)     NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
                                PRIMARY KEY (id),
                                UNIQUE KEY uq_refresh_token (token),
                                INDEX idx_refresh_user_id   (user_id),
                                INDEX idx_refresh_expires   (expires_at),
                                CONSTRAINT fk_refresh_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
     
