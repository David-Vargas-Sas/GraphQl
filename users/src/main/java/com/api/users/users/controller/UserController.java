package com.api.users.users.controller;

import com.api.users.users.dto.UserCreateDto;
import com.api.users.users.dto.UserResponseDto;
import com.api.users.users.dto.UserUpdateDto;
import com.api.users.users.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/administrador/users")
@Tag(name = "Usuarios", description = "Gestion de usuarios")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    @Operation(summary = "Obtener todos los usuarios")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<UserResponseDto>> getAll() {
        logger.info("Solicitud para obtener todos los usuarios");
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID")
    public ResponseEntity<UserResponseDto> getById(
            @PathVariable @Parameter(description = "ID del usuario") Long id) {

        logger.info("Solicitud para obtener usuario con id: {}", id);
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/{id}/basic")
    @Operation(summary = "Obtener datos basicos de usuario por ID")
    public ResponseEntity<UserResponseDto> getByIdBasic(
            @PathVariable @Parameter(description = "ID del usuario") Long id) {

        logger.info("Solicitud para obtener datos basicos de usuario con id: {}", id);
        return ResponseEntity.ok(userService.findByIdBasic(id));
    }

    @GetMapping("/paginated")
    @Operation(summary = "Obtener usuarios paginados")
    public ResponseEntity<Page<UserResponseDto>> getAllPaginated(
            @RequestParam(defaultValue = "0") @Parameter(description = "Numero de pagina") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Tamano de pagina") int size,
            @RequestParam(defaultValue = "id") @Parameter(description = "Campo por el que ordenar") String sortBy,
            @RequestParam(defaultValue = "asc") @Parameter(description = "Direccion de ordenamiento") String sortDirection) {

        logger.info("Solicitud paginada - page: {}, size: {}, sortBy: {}, direction: {}",
                page, size, sortBy, sortDirection);

        return ResponseEntity.ok(userService.findAllPaginated(page, size, sortBy, sortDirection));
    }

    @PostMapping
    @Operation(summary = "Crear un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    public ResponseEntity<UserResponseDto> create(
            @Valid
            @RequestBody
            @Parameter(description = "Datos del usuario") UserCreateDto createDto) {

        logger.info("Solicitud para crear usuario");
        UserResponseDto created = userService.create(createDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar usuario")
    public ResponseEntity<UserResponseDto> update(
            @PathVariable @Parameter(description = "ID del usuario") Long id,
            @Valid @RequestBody UserUpdateDto updateDto
    ) {

        logger.info("Solicitud para actualizar usuario id={}", id);
        return ResponseEntity.ok(userService.update(id, updateDto));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Activar o desactivar usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "No encontrado")
    })
    public ResponseEntity<String> toggleStatus(
            @PathVariable @Parameter(description = "ID del usuario") Long id) {

        logger.info("Solicitud para cambiar estado de usuario id={}", id);
        return ResponseEntity.ok(userService.toggleActive(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID del usuario") Long id) {

        logger.info("Solicitud para eliminar usuario id={}", id);
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
