package com.zapak.games.dto.requestDTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GameRegistrationRequest {
    @NotNull
    private Long userId;

    @NotNull
    private Long gameId;

    @NotBlank
    private String uniqueDeviceId;
}
