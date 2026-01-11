package com.zapak.games.dto.requestDTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GameProgressionRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long gameId;

    @NotNull
    private Long score;

    private Long rewardId;

}
