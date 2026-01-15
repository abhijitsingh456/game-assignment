package com.zapak.games.dto.responseDTO;

import lombok.Data;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
public class CountryLeaderboardResponse {
    private String countryName;

    public Map<String, ArrayList<GlobalLeaderboardResponse.User>> leaders;
}
