package com.zapak.games.repository;

import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.dto.responseDTO.LeaderboardRow;
import com.zapak.games.entity.GameProgressionEntity;
import com.zapak.games.entity.GameRegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface GameProgressionRepository extends JpaRepository<GameProgressionEntity, Long> {
    @Query(value = """
    SELECT
        g.game_id     AS gameId,
        g.name        AS gameName,
        u.user_id     AS userId,
        u.username    AS username,
        u.country     AS country,
        ranked.score      AS score
    FROM (
        SELECT
            gp.*,
            DENSE_RANK() OVER (
                PARTITION BY gp.game_id
                ORDER BY gp.score DESC
            ) AS dr
        FROM game_progression_entity gp
    ) ranked
    JOIN user_entity u ON ranked.user_id = u.user_id
    JOIN game_entity g ON ranked.game_id = g.game_id
    WHERE ranked.dr <= :limit
    ORDER BY g.game_id, ranked.score DESC;
    """, nativeQuery = true)
    List<LeaderboardRow> findTopXDistinctScoresPerGame(Long limit);

    @Query(value = """
    SELECT
        g.game_id    AS gameId,
        g.name       AS gameName,
        u.user_id    AS userId,
        u.username   AS username,
        u.country    AS country,
        ranked.score AS score
    FROM (
        SELECT
            gp.user_id,
            gp.game_id,
            gp.score,
            u.country,
            DENSE_RANK() OVER (
                PARTITION BY u.country, gp.game_id
                ORDER BY gp.score DESC
            ) AS rn
        FROM game_progression_entity gp
        JOIN user_entity u
            ON gp.user_id = u.user_id
    ) ranked
    JOIN game_entity g
        ON ranked.game_id = g.game_id
    JOIN user_entity u
        ON ranked.user_id = u.user_id
    WHERE ranked.rn <= :limit
    ORDER BY ranked.country, g.game_id, ranked.score DESC;
    """, nativeQuery = true)
    List<LeaderboardRow> findTopXDistinctScoresPerCountryPerGame(Long limit);

    Optional<GameProgressionEntity> findByUser_UserIdAndGame_GameId(Long userId, Long gameId);

}
