package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateNovedadRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateNovedadRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.NovedadDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.NovedadService;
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
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/novedades")
@RequiredArgsConstructor
@Tag(name = "Novedades", description = "Gestión de novedades e incidencias")
@SecurityRequirement(name = "Bearer Authentication")
public class NovedadController {

    private final NovedadService novedadService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Listar novedades")
    public ResponseEntity<ApiResponse<Page<NovedadDTO>>> getAllNovedades(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success("Novedades obtenidas", novedadService.getAllNovedades(pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Obtener novedad por ID")
    public ResponseEntity<ApiResponse<NovedadDTO>> getNovedadById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Novedad encontrada", novedadService.getNovedadById(id)));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Crear novedad")
    public ResponseEntity<ApiResponse<NovedadDTO>> createNovedad(
            @AuthenticationPrincipal Usuario usuario,
            @Valid @RequestBody CreateNovedadRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Novedad creada",
                        novedadService.createNovedad(usuario.getIdUsuario(), request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @Operation(summary = "Actualizar novedad")
    public ResponseEntity<ApiResponse<NovedadDTO>> updateNovedad(@PathVariable Long id,
            @Valid @RequestBody UpdateNovedadRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Novedad actualizada", novedadService.updateNovedad(id, request)));
    }
}
