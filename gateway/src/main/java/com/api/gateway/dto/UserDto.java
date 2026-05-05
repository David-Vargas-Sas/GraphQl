package com.api.gateway.dto;

public record UserDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        String username,
        String phone,
        Long companyId,
        String role,
        Boolean active
) {
}
