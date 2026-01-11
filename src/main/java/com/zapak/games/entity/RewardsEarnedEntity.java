package com.zapak.games.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


//records different rewards earned by different players across different games
@Getter
@Setter
@Entity
public class RewardsEarnedEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="rewards_earned_id")
    private Long rewardsEarnedId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private GameEntity game;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rewards_id", nullable = false)
    private RewardsEntity rewardsEntity;
}
