package com.api.sgdea.sgdea.graphql;

import com.api.sgdea.sgdea.dto.CompanyCreateDto;
import com.api.sgdea.sgdea.dto.CompanyResponseDto;
import com.api.sgdea.sgdea.dto.CompanyUpdateDto;
import com.api.sgdea.sgdea.service.CompanyService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CompanyGraphqlController {

    private final CompanyService companyService;

    public CompanyGraphqlController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @QueryMapping
    public List<CompanyResponseDto> companies() {
        return companyService.findAll();
    }

    @QueryMapping
    public CompanyResponseDto companyById(@Argument Long id) {
        return companyService.findById(id);
    }

    @MutationMapping
    public CompanyResponseDto createCompany(@Argument("input") CompanyCreateDto createDto) {
        return companyService.create(createDto);
    }

    @MutationMapping
    public CompanyResponseDto updateCompany(@Argument Long id, @Argument("input") CompanyUpdateDto updateDto) {
        return companyService.update(id, updateDto);
    }

    @MutationMapping
    public String toggleCompanyStatus(@Argument Long id) {
        return companyService.toggleActive(id);
    }

    @MutationMapping
    public Boolean deleteCompany(@Argument Long id) {
        companyService.delete(id);
        return true;
    }
}
