package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.mapper.UserMapper;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import kh.edu.istad.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.cfg.MapperBuilder;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
//    private final MapperBuilder mapperBuilder;
    private final UserMapper userMapper;

    @Override
    public void deleteById(UUID uuid) {
        // return null;
        User user = userRepository.findById(uuid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found"
                ));
        userRepository.delete(user);
    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {


//        Validate username
//        if (userRepository.existsByUsername(userCreateRequest.username())){
//            throw new ResponseStatusException(
//                    HttpStatus.CONFLICT, "Username already exits."
//            );
//        }

        userRepository.findByUsername(userCreateRequest.username())
                .ifPresent((User user) -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT, "Username already exists."
                    );
                });

        userRepository.findByUsernameAndIsActiveTrue(userCreateRequest.username())
                .ifPresent((User user) -> {
                    throw  new ResponseStatusException(
                            HttpStatus.CONFLICT, "Username already exists."
                    );
                });



        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId());

        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found, Please try again!"
                ));
    }

    @Override
    public UserResponse updateById(UUID uuid, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(uuid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found"
                ));
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);

        userRepository.save(user);

        return userMapper.mapUserToUserResponse(user);
    }


}