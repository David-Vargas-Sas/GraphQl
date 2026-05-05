package com.api.users.users.service;

import com.api.users.users.dto.UserCreateDto;
import com.api.users.users.dto.UserResponseDto;
import com.api.users.users.dto.UserUpdateDto;
import com.api.users.users.entity.User;
import com.api.users.users.exception.BusinessException;
import com.api.users.users.exception.ResourceNotFoundException;
import com.api.users.users.mapper.UserMapper;
import com.api.users.users.repository.UserRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponseDto findById(Long id) {
        return userMapper.toResponseDto(findEntityById(id));
    }

    @Transactional(readOnly = true)
    public UserResponseDto findByIdBasic(Long id) {
        return userMapper.toResponseDto(findEntityById(id));
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> findByCompanyId(Long companyId) {
        return userRepository.findByCompanyId(companyId)
                .stream()
                .map(userMapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<UserResponseDto> findAllPaginated(int page, int size, String sortBy, String sortDirection) {
        Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection).orElse(Sort.Direction.ASC);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return userRepository.findAll(pageable).map(userMapper::toResponseDto);
    }

    @Transactional
    public UserResponseDto create(UserCreateDto createDto) {
        validateEmailIsAvailable(createDto.getEmail());
        validateUsernameIsAvailable(createDto.getUsername());

        User user = userMapper.toEntity(createDto);
        User savedUser = userRepository.save(user);
        return userMapper.toResponseDto(savedUser);
    }

    @Transactional
    public UserResponseDto update(Long id, UserUpdateDto updateDto) {
        User user = findEntityById(id);

        validateEmailIsAvailableForUpdate(updateDto.getEmail(), id);
        validateUsernameIsAvailableForUpdate(updateDto.getUsername(), id);

        userMapper.updateEntity(user, updateDto);
        User updatedUser = userRepository.save(user);
        return userMapper.toResponseDto(updatedUser);
    }

    @Transactional
    public String toggleActive(Long id) {
        User user = findEntityById(id);
        user.setActive(!Boolean.TRUE.equals(user.getActive()));
        userRepository.save(user);

        return Boolean.TRUE.equals(user.getActive())
                ? "Usuario activado correctamente"
                : "Usuario desactivado correctamente";
    }

    @Transactional
    public void delete(Long id) {
        User user = findEntityById(id);
        userRepository.delete(user);
    }

    private User findEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un usuario con id " + id));
    }

    private void validateEmailIsAvailable(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException("Ya existe un usuario con el email " + email);
        }
    }

    private void validateEmailIsAvailableForUpdate(String email, Long id) {
        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new BusinessException("Ya existe un usuario con el email " + email);
        }
    }

    private void validateUsernameIsAvailable(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new BusinessException("Ya existe un usuario con el username " + username);
        }
    }

    private void validateUsernameIsAvailableForUpdate(String username, Long id) {
        if (userRepository.existsByUsernameAndIdNot(username, id)) {
            throw new BusinessException("Ya existe un usuario con el username " + username);
        }
    }
}
