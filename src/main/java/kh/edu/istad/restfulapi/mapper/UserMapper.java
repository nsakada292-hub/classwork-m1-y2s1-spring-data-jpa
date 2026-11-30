package kh.edu.istad.restfulapi.mapper;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

//@Component
@Mapper(componentModel = "spring")
public interface UserMapper {

//    public UserResponse mapUserToUserResponse(User user){
//        return UserResponse.builder()
//                .id(user.getId())
//                .fullname(user.getFullName())
//                .isActive(user.getIsActive())
//                .build();
//    }

//    writing mapping logic
//    source type = user entity as parameter
//    target type = userResponse dto as return type

    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest, @MappingTarget User user);

}
