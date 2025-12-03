package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateLaboratorioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateLaboratorioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.LaboratorioDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.LaboratorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/laboratorios")
@RequiredArgsConstructor
@Tag(name = "Laboratorios", description = "Gestión de laboratorios")
@SecurityRequirement(name = "Bearer Authentication")
public class LaboratorioController {

    private final LaboratorioService laboratorioService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Listar laboratorios")
    public ResponseEntity<ApiResponse<Page<LaboratorioDTO>>> getAllLaboratorios(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity
                .ok(ApiResponse.success("Laboratorios obtenidos", laboratorioService.getAllLaboratorios(pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Obtener laboratorio por ID")
    public ResponseEntity<ApiResponse<LaboratorioDTO>> getLaboratorioById(@PathVariable Long id) {
        return ResponseEntity
                .ok(ApiResponse.success("Laboratorio encontrado", laboratorioService.getLaboratorioById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @Operation(summary = "Crear laboratorio")
    public ResponseEntity<ApiResponse<LaboratorioDTO>> createLaboratorio(
            @Valid @RequestBody CreateLaboratorioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Laboratorio creado", laboratorioService.createLaboratorio(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @Operation(summary = "Actualizar laboratorio")
    public ResponseEntity<ApiResponse<LaboratorioDTO>> updateLaboratorio(@PathVariable Long id,
            @Valid @RequestBody UpdateLaboratorioRequest request) {
        return ResponseEntity
                .ok(ApiResponse.success("Laboratorio actualizado", laboratorioService.updateLaboratorio(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar laboratorio")
    public ResponseEntity<ApiResponse<Void>> deleteLaboratorio(@PathVariable Long id) {
        laboratorioService.deleteLaboratorio(id);
        return ResponseEntity.ok(ApiResponse.success("Laboratorio eliminado", null));
    }
}
