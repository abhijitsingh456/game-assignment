package com.zapak.games.repository;

import com.zapak.games.entity.GameProgressionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameProgressionRepository extends JpaRepository<GameProgressionEntity, Long> {
    long countByGame_GameIdAndScoreGreaterThan(Long gameId, Long score);
}
