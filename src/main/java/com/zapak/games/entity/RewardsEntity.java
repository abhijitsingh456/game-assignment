package com.zapak.games.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


//defines different types of rewards
@Getter
@Setter
@Entity
public class RewardsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="reward_id")
    private Long rewardId;

    @Column(name="name")
    private String name;

}
