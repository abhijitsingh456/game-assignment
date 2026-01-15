package com.zapak.games.controller;


import com.zapak.games.dto.responseDTO.CountryLeaderboardResponse;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.dto.responseDTO.GlobalLeaderboardResponse;
import com.zapak.games.dto.responseDTO.LeaderboardRow;
import com.zapak.games.service.LeaderboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games/leaderboard")
@RequiredArgsConstructor
public class LeaderBoardController {

    private final LeaderboardService leaderboardService;

    @GetMapping("/global/{count}")
    public List<GlobalLeaderboardResponse> getGlobalLeaderBoard(@PathVariable Long count){
        return  leaderboardService.getGlobalLeaderBoard(count);
    }

    @GetMapping("/country/{count}")
    public List<CountryLeaderboardResponse> getCountryLeaderBoard(@PathVariable Long count){
        return  leaderboardService.getCountryLeaderBoard(count);
    }

}
