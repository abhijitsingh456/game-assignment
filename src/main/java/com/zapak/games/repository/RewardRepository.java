package com.zapak.games.repository;

import com.zapak.games.entity.RewardsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardRepository extends JpaRepository<RewardsEntity, Long> {
}
