package com.zapak.games.service.impl;

import com.zapak.games.dto.requestDTO.GameProgressionRequest;
import com.zapak.games.dto.responseDTO.GameProgressionResponse;
import com.zapak.games.entity.*;
import com.zapak.games.exception.ConflictException;
import com.zapak.games.exception.ResourceNotFoundException;
import com.zapak.games.repository.*;
import com.zapak.games.service.GameProgressionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static com.zapak.games.enums.Level.*;


@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class GameProgressionServiceImpl implements GameProgressionService {

    private final UserRepository userRepository;
    private final GameRepository gameRepository;
    private final GameRegistrationRepository gameRegistrationRepository;
    private final RewardRepository rewardRepository;
    private final RewardsEarnedRepository rewardsEarnedRepository;
    private final GameProgressionRepository gameProgressionRepository;

    @Override
    public GameProgressionResponse updateProgression(GameProgressionRequest gameProgressionRequest){

        UserEntity userEntity = userRepository.findById(gameProgressionRequest.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("User does not exist"));

        GameEntity gameEntity = gameRepository.findById(gameProgressionRequest.getGameId())
                .orElseThrow(()->new ResourceNotFoundException("Game does not exist"));

        RewardsEntity rewardsEntity = rewardRepository.findById(gameProgressionRequest.getRewardId())
                .orElseThrow(()->new ResourceNotFoundException("Reward does not exist"));

        if(!gameRegistrationRepository.existsByUser_UserIdAndGame_GameId(userEntity.getUserId(), gameEntity.getGameId())){
            throw new ConflictException("User is not registered for the game");
        }

        GameProgressionEntity gameProgressionEntity =
                gameProgressionRepository
                        .findByUser_UserIdAndGame_GameId(
                                gameProgressionRequest.getUserId(),
                                gameProgressionRequest.getGameId()
                        )
                        .orElseGet(GameProgressionEntity::new);

        gameProgressionEntity.setUser(userEntity);
        gameProgressionEntity.setGame(gameEntity);

        //storing the score and then the level accordingly
        Long score = gameProgressionRequest.getScore();
        gameProgressionEntity.setScore(score);
        if(score<=50){
            gameProgressionEntity.setLevel(BEGINNER);
        }else if(score>50 && score<=100){
            gameProgressionEntity.setLevel(EXPERT);
        }else{
            gameProgressionEntity.setLevel(LEGEND);
        }

        RewardsEarnedEntity rewardsEarnedEntity = new RewardsEarnedEntity();
        rewardsEarnedEntity.setUser(userEntity);
        rewardsEarnedEntity.setGame(gameEntity);
        rewardsEarnedEntity.setRewardsEntity(rewardsEntity);
        rewardsEarnedRepository.save(rewardsEarnedEntity);

        return toGameProgressionResponse(gameProgressionRepository.save(gameProgressionEntity),rewardsEarnedEntity.getRewardsEarnedId());
    }

    private GameProgressionResponse toGameProgressionResponse(GameProgressionEntity gameProgressionEntity, Long rewardId){
        GameProgressionResponse gameProgressionResponse = new GameProgressionResponse();
        gameProgressionResponse.setProgressionId(gameProgressionEntity.getProgressionId());
        gameProgressionResponse.setUserId(gameProgressionEntity.getUser().getUserId());
        gameProgressionResponse.setGameId(gameProgressionEntity.getGame().getGameId());
        gameProgressionResponse.setScore(gameProgressionEntity.getScore());
        gameProgressionResponse.setLevel(gameProgressionEntity.getLevel());
        gameProgressionResponse.setUpdatedOn(gameProgressionEntity.getUpdatedOn());
        return gameProgressionResponse;
    }
}
