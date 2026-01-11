package com.zapak.games.controller;


import com.zapak.games.dto.responseDTO.GlobalLeaderboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/games/leaderboard")
@RequiredArgsConstructor
public class LeaderBoardController {

    @GetMapping("/global/{count}")
    public GlobalLeaderboardResponse getGlobalLeaderBoard(@PathVariable Long count){

    }

    @GetMapping("/country/{country}/{count}")
    public GlobalLeaderboardResponse
}
