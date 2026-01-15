-- ===============================
-- ENUMS
-- ===============================

CREATE TYPE platform AS ENUM ('ANDROID', 'iOS', 'WINDOWS');
CREATE TYPE level AS ENUM ('BEGINNER','EXPERT','LEGEND');

-- ===============================
-- TABLES
-- ===============================

CREATE TABLE user_entity (
    user_id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    country VARCHAR(100)
);

CREATE TABLE game_entity (
    game_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    platform platform NOT NULL
);

CREATE TABLE rewards_entity (
    reward_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL
);

CREATE TABLE device_entity (
    device_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    unique_device_id VARCHAR(255) NOT NULL,
    platform platform NOT NULL,
    CONSTRAINT fk_device_user FOREIGN KEY (user_id)
        REFERENCES user_entity(user_id) ON DELETE CASCADE,
    CONSTRAINT uq_unique_device UNIQUE (unique_device_id)
);

CREATE TABLE game_registration_entity (
    registration_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    game_id BIGINT NOT NULL,
    device_id BIGINT NOT NULL,
    registered_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_registration_user FOREIGN KEY (user_id)
        REFERENCES user_entity(user_id),
    CONSTRAINT fk_registration_game FOREIGN KEY (game_id)
        REFERENCES game_entity(game_id),
    CONSTRAINT fk_registration_device FOREIGN KEY (device_id)
        REFERENCES device_entity(device_id),
    CONSTRAINT uq_user_game UNIQUE (user_id, game_id)
);

CREATE TABLE rewards_earned_entity (
    rewards_earned_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    game_id BIGINT NOT NULL,
    rewards_id BIGINT NOT NULL,
    CONSTRAINT fk_rewards_earned_user FOREIGN KEY (user_id)
        REFERENCES user_entity(user_id),
    CONSTRAINT fk_rewards_earned_game FOREIGN KEY (game_id)
        REFERENCES game_entity(game_id),
    CONSTRAINT fk_rewards_earned_reward FOREIGN KEY (rewards_id)
        REFERENCES rewards_entity(reward_id)
);

CREATE TABLE game_progression_entity (
    progression_id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    game_id BIGINT NOT NULL,
    score BIGINT NOT NULL DEFAULT 0,
    level level NOT NULL,
    updated_on TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_progression_user FOREIGN KEY (user_id)
        REFERENCES user_entity(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_progression_game FOREIGN KEY (game_id)
        REFERENCES game_entity(game_id) ON DELETE CASCADE,
    CONSTRAINT uq_user_game_progression UNIQUE (user_id, game_id)
);

CREATE INDEX idx_progression_game_user_score
ON game_progression_entity (game_id, user_id, score DESC);

CREATE INDEX idx_user_country
ON user_entity (user_id, country);

-- ===============================
-- SAMPLE DATASET
-- ===============================

-- ===============================
-- USERS (7 USERS, MULTIPLE COUNTRIES)
-- ===============================

INSERT INTO user_entity (user_id, username, country) VALUES
(1, 'alice',   'India'),
(2, 'bob',     'USA'),
(3, 'charlie', 'India'),
(4, 'diana',   'Germany'),
(5, 'eve',     'USA'),
(6, 'frank',   'India'),
(7, 'grace',   'Germany');

-- ===============================
-- GAMES (3 GAMES)
-- ===============================

INSERT INTO game_entity (game_id, name, platform) VALUES
(1, 'Space Invaders', 'ANDROID'),
(2, 'Mystic Quest',   'iOS'),
(3, 'Battle Arena',   'WINDOWS');

-- ===============================
-- DEVICES (ALL USERS HAVE DEVICES)
-- ===============================

INSERT INTO device_entity (device_id, user_id, unique_device_id, platform) VALUES
(1, 1, 'ANDROID-ALICE',   'ANDROID'),
(2, 2, 'ANDROID-BOB',     'ANDROID'),
(3, 3, 'ANDROID-CHARLIE', 'ANDROID'),
(4, 4, 'WINDOWS-DIANA',   'WINDOWS'),
(5, 5, 'ANDROID-EVE',     'ANDROID'),
(6, 6, 'ANDROID-FRANK',   'ANDROID'),
(7, 7, 'WINDOWS-GRACE',   'WINDOWS');

-- ===============================
-- GAME REGISTRATIONS
-- ===============================

INSERT INTO game_registration_entity
(user_id, game_id, device_id, registered_at) VALUES

-- Space Invaders
(1, 1, 1, NOW()),
(2, 1, 2, NOW()),
(3, 1, 3, NOW()),
(5, 1, 5, NOW()),
(6, 1, 6, NOW()),

-- Mystic Quest
(1, 2, 1, NOW()),
(2, 2, 2, NOW()),
(5, 2, 5, NOW()),

-- Battle Arena
(4, 3, 4, NOW()),
(7, 3, 7, NOW());

-- ===============================
-- GAME PROGRESSION (RANKING DATA)
-- ===============================

-- Space Invaders (Game 1)
INSERT INTO game_progression_entity
(user_id, game_id, score, level, updated_on) VALUES
(6, 1, 3200, 'LEGEND',   NOW()),
(1, 1, 2800, 'EXPERT',   NOW()),
(2, 1, 2600, 'EXPERT',   NOW()),
(5, 1, 2100, 'BEGINNER', NOW()),
(3, 1, 1800, 'BEGINNER', NOW());

-- Mystic Quest (Game 2)
INSERT INTO game_progression_entity
(user_id, game_id, score, level, updated_on) VALUES
(5, 2, 3000, 'LEGEND', NOW()),
(2, 2, 2700, 'EXPERT', NOW()),
(1, 2, 2400, 'EXPERT', NOW());

-- Battle Arena (Game 3)
INSERT INTO game_progression_entity
(user_id, game_id, score, level, updated_on) VALUES
(7, 3, 3500, 'LEGEND', NOW()),
(4, 3, 2900, 'EXPERT', NOW());