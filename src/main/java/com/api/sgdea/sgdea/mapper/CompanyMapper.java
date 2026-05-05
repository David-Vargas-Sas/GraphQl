package com.api.sgdea.sgdea.mapper;

import com.api.sgdea.sgdea.dto.CompanyCreateDto;
import com.api.sgdea.sgdea.dto.CompanyResponseDto;
import com.api.sgdea.sgdea.dto.CompanyUpdateDto;
import com.api.sgdea.sgdea.entity.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(CompanyCreateDto createDto) {
        Company company = new Company();
        company.setName(createDto.getName());
        company.setNit(createDto.getNit());
        company.setAddress(createDto.getAddress());
        company.setPhone(createDto.getPhone());
        company.setEmail(createDto.getEmail());
        company.setActive(createDto.getActive() != null ? createDto.getActive() : true);
        return company;
    }

    public void updateEntity(Company company, CompanyUpdateDto updateDto) {
        company.setName(updateDto.getName());
        company.setNit(updateDto.getNit());
        company.setAddress(updateDto.getAddress());
        company.setPhone(updateDto.getPhone());
        company.setEmail(updateDto.getEmail());
        company.setActive(updateDto.getActive() != null ? updateDto.getActive() : company.getActive());
    }

    public CompanyResponseDto toResponseDto(Company company) {
        CompanyResponseDto responseDto = new CompanyResponseDto();
        responseDto.setId(company.getId());
        responseDto.setName(company.getName());
        responseDto.setNit(company.getNit());
        responseDto.setAddress(company.getAddress());
        responseDto.setPhone(company.getPhone());
        responseDto.setEmail(company.getEmail());
        responseDto.setLogoFileName(company.getLogoFileName());
        responseDto.setLogoContentType(company.getLogoContentType());
        responseDto.setLogoSize(company.getLogoSize());
        responseDto.setActive(company.getActive());
        responseDto.setCreatedAt(company.getCreatedAt());
        responseDto.setUpdatedAt(company.getUpdatedAt());
        return responseDto;
    }
}
