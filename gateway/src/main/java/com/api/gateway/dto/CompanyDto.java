package com.api.gateway.dto;

public record CompanyDto(
        Long id,
        String name,
        String nit,
        String address,
        String phone,
        String email,
        Boolean active
) {
}
