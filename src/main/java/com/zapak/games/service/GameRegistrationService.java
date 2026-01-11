package com.zapak.games.service;

import com.zapak.games.dto.requestDTO.GameRegistrationRequest;
import com.zapak.games.dto.responseDTO.GameRegistrationResponse;
import com.zapak.games.repository.GameRegistrationRepository;

public interface GameRegistrationService {
    GameRegistrationResponse createRegistration(GameRegistrationRequest gameRegistrationRequest);
}
