package com.zapak.games.dto.responseDTO;

import lombok.Data;

import java.util.List;

@Data
public class GlobalLeaderboardResponse {

    private String gameName;
    private List<User> leaders;

    @Data
    public static class User{
        private String username;
        private String country;
        private Long score;
    }
}
