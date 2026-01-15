package com.zapak.games.entity;


import com.zapak.games.enums.Level;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Getter
@Setter
@Entity
public class GameProgressionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="progression_id")
    private Long progressionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private GameEntity game;

    @Column(name = "score")
    private Long score;

    //level auto updates on the score accumulated
    @Column(name = "level")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Level level;

    @Column(name="updated_on", nullable = false)
    private Instant updatedOn;

    @PrePersist
    protected void onCreate() {
        this.updatedOn = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() { this.updatedOn = Instant.now(); }
}
