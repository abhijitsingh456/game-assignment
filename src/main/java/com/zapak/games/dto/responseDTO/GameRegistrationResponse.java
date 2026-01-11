package com.zapak.games.dto.responseDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

@Data
public class GameRegistrationResponse {

    private Long userId;

    private Long gameId;

    private String uniqueDeviceId;

    private Instant registeredAt;

}
