package com.zapak.games.controller;


import com.zapak.games.dto.requestDTO.GameRegistrationRequest;
import com.zapak.games.dto.responseDTO.GameRegistrationResponse;
import com.zapak.games.service.GameRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games/registration")
@RequiredArgsConstructor
public class GameRegistrationController {

    private final GameRegistrationService gameRegistrationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameRegistrationResponse createRegistration(@Valid @RequestBody GameRegistrationRequest gameRegistrationRequest){

        return gameRegistrationService.createRegistration(gameRegistrationRequest);

    }
}
