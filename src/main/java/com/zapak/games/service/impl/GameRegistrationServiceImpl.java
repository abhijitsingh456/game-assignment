package com.zapak.games.service.impl;

import com.zapak.games.dto.requestDTO.GameRegistrationRequest;
import com.zapak.games.dto.responseDTO.GameRegistrationResponse;
import com.zapak.games.entity.DeviceEntity;
import com.zapak.games.entity.GameEntity;
import com.zapak.games.entity.GameRegistrationEntity;
import com.zapak.games.entity.UserEntity;
import com.zapak.games.exception.ConflictException;
import com.zapak.games.exception.ResourceNotFoundException;
import com.zapak.games.repository.DeviceRepository;
import com.zapak.games.repository.GameRegistrationRepository;
import com.zapak.games.repository.GameRepository;
import com.zapak.games.repository.UserRepository;
import com.zapak.games.service.GameRegistrationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class GameRegistrationServiceImpl implements GameRegistrationService {

    private final GameRegistrationRepository gameRegistrationRepository;
    private final UserRepository userRepository;
    private final DeviceRepository deviceRepository;
    private final GameRepository gameRepository;

    @Override
    public GameRegistrationResponse createRegistration(GameRegistrationRequest gameRegistrationRequest){

        UserEntity userEntity = userRepository.findById(gameRegistrationRequest.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("User does not exist"));

        DeviceEntity deviceEntity = deviceRepository.findByUniqueDeviceId(gameRegistrationRequest.getUniqueDeviceId())
                .orElseThrow(()->new ResourceNotFoundException("Device with this ID does not exist"));

        GameEntity gameEntity = gameRepository.findById(gameRegistrationRequest.getGameId())
                .orElseThrow(()->new ResourceNotFoundException("Game does not exist"));


        if(gameRegistrationRepository.existsByUser_UserIdAndGame_GameId(userEntity.getUserId(), gameEntity.getGameId())){
            throw new ConflictException("User already registered for the game");
        }

        if(!Objects.equals(userEntity.getUserId(), deviceEntity.getUser().getUserId())){
            throw new ConflictException("Device Does Not belong to the User ID provided");
        }

        if(!Objects.equals(gameEntity.getPlatform(), deviceEntity.getPlatform())){
            throw new ConflictException("This Device is not compatible for the game");
        }

        GameRegistrationEntity gameRegistrationEntity = new GameRegistrationEntity();
        gameRegistrationEntity.setUser(userEntity);
        gameRegistrationEntity.setGame(gameEntity);
        gameRegistrationEntity.setDevice(deviceEntity);

        return toGameRegistrationResponse(gameRegistrationRepository.save(gameRegistrationEntity));
    }

    public GameRegistrationResponse toGameRegistrationResponse(GameRegistrationEntity gameRegistration){
        GameRegistrationResponse gameRegistrationResponse = new GameRegistrationResponse();

        gameRegistrationResponse.setUserId(gameRegistration.getUser().getUserId());
        gameRegistrationResponse.setGameId(gameRegistration.getGame().getGameId());
        gameRegistrationResponse.setUniqueDeviceId(gameRegistration.getDevice().getUniqueDeviceId());
        gameRegistrationResponse.setRegisteredAt(gameRegistration.getRegisteredAt());

        return gameRegistrationResponse;
    }
}
