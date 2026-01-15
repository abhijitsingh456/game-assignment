package com.zapak.games.entity;

import com.zapak.games.enums.Platform;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class GameEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="game_id")
    private Long gameId;

    @Column(name="name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "platform")
    private Platform platform;
}
