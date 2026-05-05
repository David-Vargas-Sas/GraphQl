package com.api.users.graphql;

import com.api.users.users.dto.UserCreateDto;
import com.api.users.users.dto.UserResponseDto;
import com.api.users.users.dto.UserUpdateDto;
import com.api.users.users.service.UserService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class UserGraphqlController {

    private final UserService userService;

    public UserGraphqlController(UserService userService) {
        this.userService = userService;
    }

    @QueryMapping
    public List<UserResponseDto> users() {
        return userService.findAll();
    }

    @QueryMapping
    public UserResponseDto userById(@Argument Long id) {
        return userService.findById(id);
    }

    @QueryMapping
    public List<UserResponseDto> usersByCompanyId(@Argument Long companyId) {
        return userService.findByCompanyId(companyId);
    }

    @MutationMapping
    public UserResponseDto createUser(@Argument("input") UserCreateDto createDto) {
        return userService.create(createDto);
    }

    @MutationMapping
    public UserResponseDto updateUser(@Argument Long id, @Argument("input") UserUpdateDto updateDto) {
        return userService.update(id, updateDto);
    }

    @MutationMapping
    public String toggleUserStatus(@Argument Long id) {
        return userService.toggleActive(id);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        userService.delete(id);
        return true;
    }
}
