package com.zapak.games.repository;

import com.zapak.games.entity.GameRegistrationEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GameRegistrationRepository extends JpaRepository<GameRegistrationEntity, Long> {
    Boolean existsByUser_UserIdAndGame_GameId(Long userId, Long gameId);
}
