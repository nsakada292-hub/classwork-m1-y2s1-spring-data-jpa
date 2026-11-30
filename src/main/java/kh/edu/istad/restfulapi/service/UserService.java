package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // Delete user by ID
    // Return type
    // parameter type
    void deleteById(UUID uuid);

    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse updateById(UUID uuid, UserUpdateRequest userUpdateRequest);

}