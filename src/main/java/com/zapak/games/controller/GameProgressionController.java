package com.zapak.games.controller;


import com.zapak.games.dto.requestDTO.GameProgressionRequest;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.service.GameProgressionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games/progression")
@RequiredArgsConstructor
public class GameProgressionController {

    private final GameProgressionService gameProgressionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameProgressionResponse createProgressions(@Valid @RequestBody GameProgressionRequest gameProgressionRequest){

        return gameProgressionService.updateProgression(gameProgressionRequest);

    }
}
