package com.zapak.games.dto.responseDTO;

public interface LeaderboardRow {
    Long getGameId();
    String getGameName();
    Long getUserId();
    String getUsername();
    String getCountry();
    Long getScore();
}
