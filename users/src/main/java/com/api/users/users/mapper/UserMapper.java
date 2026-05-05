package com.api.users.users.mapper;

import com.api.users.users.dto.UserCreateDto;
import com.api.users.users.dto.UserResponseDto;
import com.api.users.users.dto.UserUpdateDto;
import com.api.users.users.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserCreateDto createDto) {
        User user = new User();
        user.setFirstName(createDto.getFirstName());
        user.setLastName(createDto.getLastName());
        user.setEmail(createDto.getEmail());
        user.setUsername(createDto.getUsername());
        user.setPhone(createDto.getPhone());
        user.setCompanyId(createDto.getCompanyId());
        user.setRole(createDto.getRole());
        user.setActive(createDto.getActive() != null ? createDto.getActive() : true);
        return user;
    }

    public void updateEntity(User user, UserUpdateDto updateDto) {
        user.setFirstName(updateDto.getFirstName());
        user.setLastName(updateDto.getLastName());
        user.setEmail(updateDto.getEmail());
        user.setUsername(updateDto.getUsername());
        user.setPhone(updateDto.getPhone());
        user.setCompanyId(updateDto.getCompanyId());
        user.setRole(updateDto.getRole());
        user.setActive(updateDto.getActive() != null ? updateDto.getActive() : user.getActive());
    }

    public UserResponseDto toResponseDto(User user) {
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setFirstName(user.getFirstName());
        responseDto.setLastName(user.getLastName());
        responseDto.setEmail(user.getEmail());
        responseDto.setUsername(user.getUsername());
        responseDto.setPhone(user.getPhone());
        responseDto.setCompanyId(user.getCompanyId());
        responseDto.setRole(user.getRole());
        responseDto.setActive(user.getActive());
        responseDto.setCreatedAt(user.getCreatedAt());
        responseDto.setUpdatedAt(user.getUpdatedAt());
        return responseDto;
    }
}
