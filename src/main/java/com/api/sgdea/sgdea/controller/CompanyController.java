package com.api.sgdea.sgdea.controller;

import com.api.sgdea.sgdea.dto.CompanyCreateDto;
import com.api.sgdea.sgdea.dto.CompanyResponseDto;
import com.api.sgdea.sgdea.dto.CompanyUpdateDto;
import com.api.sgdea.sgdea.service.CompanyService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/administrador/companies")
@Tag(name = "Empresas", description = "Gestion de empresas")
public class CompanyController {

    private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    // =========================
    // OBTENER TODOS
    // =========================
    @GetMapping("/all")
    @Operation(summary = "Obtener todas las empresas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<CompanyResponseDto>> getAll() {
        logger.info("Solicitud para obtener todas las empresas");
        return ResponseEntity.ok(companyService.findAll());
    }

    // =========================
    // OBTENER POR ID
    // =========================
    @GetMapping("/{id}")
    @Operation(summary = "Obtener empresa por ID")
    public ResponseEntity<CompanyResponseDto> getById(
            @PathVariable @Parameter(description = "ID de la empresa") Long id) {

        logger.info("Solicitud para obtener empresa con id: {}", id);
        return ResponseEntity.ok(companyService.findById(id));
    }

    @GetMapping("/{id}/basic")
    @Operation(summary = "Obtener datos basicos de empresa por ID")
    public ResponseEntity<CompanyResponseDto> getByIdBasic(
            @PathVariable @Parameter(description = "ID de la empresa") Long id) {

        logger.info("Solicitud para obtener datos basicos de empresa con id: {}", id);
        return ResponseEntity.ok(companyService.findByIdBasic(id));
    }

    // =========================
    // OBTENER PAGINADO
    // =========================
    @GetMapping("/paginated")
    @Operation(summary = "Obtener empresas paginadas")
    public ResponseEntity<Page<CompanyResponseDto>> getAllPaginated(
            @RequestParam(defaultValue = "0") @Parameter(description = "Numero de pagina") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Tamano de pagina") int size,
            @RequestParam(defaultValue = "id") @Parameter(description = "Campo por el que ordenar") String sortBy,
            @RequestParam(defaultValue = "asc") @Parameter(description = "Direccion de ordenamiento") String sortDirection) {

        logger.info("Solicitud paginada - page: {}, size: {}, sortBy: {}, direction: {}",
                page, size, sortBy, sortDirection);

        Page<CompanyResponseDto> result = companyService.findAllPaginated(page, size, sortBy, sortDirection);
        return ResponseEntity.ok(result);
    }

    // =========================
    // CREAR
    // =========================
    @PostMapping
    @Operation(summary = "Crear una empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    public ResponseEntity<CompanyResponseDto> create(
            @Valid
            @RequestBody
            @Parameter(description = "Datos de la empresa") CompanyCreateDto createDto) {

        logger.info("Solicitud para crear empresa");
        CompanyResponseDto created = companyService.create(createDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // =========================
    // ACTUALIZAR
    // =========================
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar empresa")
    public ResponseEntity<CompanyResponseDto> update(
            @PathVariable @Parameter(description = "ID de la empresa") Long id,
            @Valid @RequestBody CompanyUpdateDto updateDto
    ) {

        logger.info("Solicitud para actualizar empresa id={}", id);
        return ResponseEntity.ok(companyService.update(id, updateDto));
    }

    // =========================
    // ACTIVAR / DESACTIVAR
    // =========================
    @PatchMapping("/{id}/status")
    @Operation(summary = "Activar o desactivar empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "No encontrado")
    })
    public ResponseEntity<String> toggleStatus(
            @PathVariable @Parameter(description = "ID de la empresa") Long id) {

        logger.info("Solicitud para cambiar estado de empresa id={}", id);
        String message = companyService.toggleActive(id);
        return ResponseEntity.ok(message);
    }

    // =========================
    // SUBIR / ACTUALIZAR LOGO
    // =========================
    @PostMapping(value = "/{id}/logo", consumes = "multipart/form-data")
    @Operation(summary = "Subir o actualizar logo de la empresa")
    public ResponseEntity<String> uploadLogo(
            @PathVariable @Parameter(description = "ID de la empresa") Long id,
            @RequestParam("file") MultipartFile file) {

        logger.info("Solicitud para subir logo empresa id={}", id);
        companyService.uploadLogo(id, file);
        return ResponseEntity.ok("Logo actualizado correctamente");
    }
}
