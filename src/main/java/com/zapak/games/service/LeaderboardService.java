package com.zapak.games.service;

import com.zapak.games.dto.responseDTO.CountryLeaderboardResponse;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.dto.responseDTO.GlobalLeaderboardResponse;
import com.zapak.games.dto.responseDTO.LeaderboardRow;

import java.util.List;

public interface LeaderboardService {
    List<GlobalLeaderboardResponse> getGlobalLeaderBoard(Long topX);
    List<CountryLeaderboardResponse> getCountryLeaderBoard(Long topX);

}
