package com.zapak.games.repository;

import com.zapak.games.entity.GameRegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRegistrationRepository extends JpaRepository<GameRegistrationEntity, Long> {
    Boolean findByUser_UserIdAndGame_GameId(Long userId, Long gameId);
}
