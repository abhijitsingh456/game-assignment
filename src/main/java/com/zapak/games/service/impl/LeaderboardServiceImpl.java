package com.zapak.games.service.impl;

import com.zapak.games.dto.responseDTO.CountryLeaderboardResponse;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.dto.responseDTO.GlobalLeaderboardResponse;
import com.zapak.games.dto.responseDTO.LeaderboardRow;
import com.zapak.games.repository.GameProgressionRepository;
import com.zapak.games.service.LeaderboardService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class LeaderboardServiceImpl implements LeaderboardService {

    private final GameProgressionRepository gameProgressionRepository;

    @Override
    public List<GlobalLeaderboardResponse> getGlobalLeaderBoard(Long topX){
        List<LeaderboardRow> leaderboardRows = gameProgressionRepository.findTopXDistinctScoresPerGame(topX);

        Map<String, ArrayList<GlobalLeaderboardResponse.User>> map = new LinkedHashMap<>();

        for(LeaderboardRow leaderboardRow: leaderboardRows){
            GlobalLeaderboardResponse.User user = createUser(leaderboardRow);
            if(!map.containsKey(leaderboardRow.getGameName())){
                map.put(leaderboardRow.getGameName(),new ArrayList<>(List.of(user)));
            }else{
                map.get(leaderboardRow.getGameName()).add(user);
            }
        }

        List<GlobalLeaderboardResponse> toReturn = new ArrayList<>();
        map.forEach((key, value)->{
            GlobalLeaderboardResponse globalLeaderboardResponse = new GlobalLeaderboardResponse();
            globalLeaderboardResponse.setGameName(key);
            globalLeaderboardResponse.setLeaders(value);
            toReturn.add(globalLeaderboardResponse);
        });
        return toReturn;

    }

    public List<CountryLeaderboardResponse> getCountryLeaderBoard(Long topX){

        List<LeaderboardRow> leaderboardRows = gameProgressionRepository.findTopXDistinctScoresPerCountryPerGame(topX);

        //{country_name: {game_name: [users]}}
        Map<String, Map<String, ArrayList<GlobalLeaderboardResponse.User>>> map = new LinkedHashMap<>();

        //for each entry in the leaderboard table
        for(LeaderboardRow leaderboardRow: leaderboardRows){

            //if the country doesn't exist in our hashmap
            if(!map.containsKey(leaderboardRow.getCountry())){

                //create a new hashmap of {game:[users]} that will be assigned to this new country
                Map<String, ArrayList<GlobalLeaderboardResponse.User>> countryLeaderMap = new LinkedHashMap<>();

                GlobalLeaderboardResponse.User user = createUser(leaderboardRow);
                countryLeaderMap.put(leaderboardRow.getGameName(),new ArrayList<>(List.of(user)));

                //add to hashmap the country name, and its {game:[users]}
                map.put(leaderboardRow.getCountry(),countryLeaderMap);

            //if the country already exists in our map
            }else{

                //if the game doesn't exist under that country
                if(!map.get(leaderboardRow.getCountry()).containsKey(leaderboardRow.getGameName())){

                    GlobalLeaderboardResponse.User user = createUser(leaderboardRow);

                    map.get(leaderboardRow.getCountry())
                            .put(leaderboardRow.getGameName(),new ArrayList<>(List.of(user)));

                //if the game does exist under this country then add the user to its list
                }else{

                    GlobalLeaderboardResponse.User user = createUser(leaderboardRow);

                    map.get(leaderboardRow.getCountry())
                            .get(leaderboardRow.getGameName())
                            .add(user);
                }
            }
        }

        List<CountryLeaderboardResponse> toReturn = new ArrayList<>();
        map.forEach((key, value)->{
            CountryLeaderboardResponse countryLeaderboardResponse = new CountryLeaderboardResponse();
            countryLeaderboardResponse.setCountryName(key);
            countryLeaderboardResponse.setLeaders(value);
            toReturn.add(countryLeaderboardResponse);
        });
        return toReturn;
    }

    private GlobalLeaderboardResponse.User createUser(LeaderboardRow leaderboardRow){
        GlobalLeaderboardResponse.User user = new GlobalLeaderboardResponse.User();
        user.setUsername(leaderboardRow.getUsername());
        user.setCountry(leaderboardRow.getCountry());
        user.setScore(leaderboardRow.getScore());
        return user;
    }


}
