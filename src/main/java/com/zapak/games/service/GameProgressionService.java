package com.zapak.games.service;

import com.zapak.games.dto.requestDTO.GameProgressionRequest;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;

public interface GameProgressionService {
    GameProgressionResponse updateProgression(GameProgressionRequest gameProgressionRequest);
}
