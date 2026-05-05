package com.api.sgdea.sgdea.service;

import com.api.sgdea.sgdea.dto.CompanyCreateDto;
import com.api.sgdea.sgdea.dto.CompanyResponseDto;
import com.api.sgdea.sgdea.dto.CompanyUpdateDto;
import com.api.sgdea.sgdea.entity.Company;
import com.api.sgdea.sgdea.exception.BusinessException;
import com.api.sgdea.sgdea.exception.ResourceNotFoundException;
import com.api.sgdea.sgdea.mapper.CompanyMapper;
import com.api.sgdea.sgdea.repository.CompanyRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public CompanyService(CompanyRepository companyRepository, CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }

    @Transactional(readOnly = true)
    public List<CompanyResponseDto> findAll() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public CompanyResponseDto findById(Long id) {
        return companyMapper.toResponseDto(findEntityById(id));
    }

    @Transactional(readOnly = true)
    public CompanyResponseDto findByIdBasic(Long id) {
        return companyMapper.toResponseDto(findEntityById(id));
    }

    @Transactional(readOnly = true)
    public Page<CompanyResponseDto> findAllPaginated(int page, int size, String sortBy, String sortDirection) {
        Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection).orElse(Sort.Direction.ASC);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return companyRepository.findAll(pageable).map(companyMapper::toResponseDto);
    }

    @Transactional
    public CompanyResponseDto create(CompanyCreateDto createDto) {
        validateNitIsAvailable(createDto.getNit());
        validateEmailIsAvailable(createDto.getEmail());

        Company company = companyMapper.toEntity(createDto);
        Company savedCompany = companyRepository.save(company);
        return companyMapper.toResponseDto(savedCompany);
    }

    @Transactional
    public CompanyResponseDto update(Long id, CompanyUpdateDto updateDto) {
        Company company = findEntityById(id);

        validateNitIsAvailableForUpdate(updateDto.getNit(), id);
        validateEmailIsAvailableForUpdate(updateDto.getEmail(), id);

        companyMapper.updateEntity(company, updateDto);
        Company updatedCompany = companyRepository.save(company);
        return companyMapper.toResponseDto(updatedCompany);
    }

    @Transactional
    public String toggleActive(Long id) {
        Company company = findEntityById(id);
        company.setActive(!Boolean.TRUE.equals(company.getActive()));
        companyRepository.save(company);

        return Boolean.TRUE.equals(company.getActive())
                ? "Empresa activada correctamente"
                : "Empresa desactivada correctamente";
    }

    @Transactional
    public void uploadLogo(Long id, MultipartFile file) {
        Company company = findEntityById(id);

        if (file == null || file.isEmpty()) {
            throw new BusinessException("El archivo del logo es obligatorio");
        }

        company.setLogoFileName(file.getOriginalFilename());
        company.setLogoContentType(file.getContentType());
        company.setLogoSize(file.getSize());
        companyRepository.save(company);
    }

    @Transactional
    public void delete(Long id) {
        Company company = findEntityById(id);
        companyRepository.delete(company);
    }

    private Company findEntityById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe una empresa con id " + id));
    }

    private void validateNitIsAvailable(String nit) {
        if (companyRepository.existsByNit(nit)) {
            throw new BusinessException("Ya existe una empresa con el NIT " + nit);
        }
    }

    private void validateNitIsAvailableForUpdate(String nit, Long id) {
        if (companyRepository.existsByNitAndIdNot(nit, id)) {
            throw new BusinessException("Ya existe una empresa con el NIT " + nit);
        }
    }

    private void validateEmailIsAvailable(String email) {
        if (email != null && companyRepository.existsByEmail(email)) {
            throw new BusinessException("Ya existe una empresa con el email " + email);
        }
    }

    private void validateEmailIsAvailableForUpdate(String email, Long id) {
        if (email != null && companyRepository.existsByEmailAndIdNot(email, id)) {
            throw new BusinessException("Ya existe una empresa con el email " + email);
        }
    }
}
