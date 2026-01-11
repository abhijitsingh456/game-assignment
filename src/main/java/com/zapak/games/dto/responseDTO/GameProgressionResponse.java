package com.zapak.games.dto.responseDTO;

import com.zapak.games.enums.Level;

import lombok.Data;

import java.time.Instant;

@Data
public class GameProgressionResponse {
    private Long progressionId;
    private Long userId;
    private Long gameId;
    private Long score;
    private Long rewardId;
    private Level level;
    private Instant updatedOn;
}
