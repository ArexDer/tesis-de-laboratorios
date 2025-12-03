package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateEquipoRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateEquipoRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.EquipoDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.EquipoService;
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
@RequestMapping("/api/v1/equipos")
@RequiredArgsConstructor
@Tag(name = "Equipos", description = "Gestión de equipos de laboratorio")
@SecurityRequirement(name = "Bearer Authentication")
public class EquipoController {

    private final EquipoService equipoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Listar equipos")
    public ResponseEntity<ApiResponse<Page<EquipoDTO>>> getAllEquipos(@PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success("Equipos obtenidos", equipoService.getAllEquipos(pageable)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Obtener equipo por ID")
    public ResponseEntity<ApiResponse<EquipoDTO>> getEquipoById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Equipo encontrado", equipoService.getEquipoById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @Operation(summary = "Crear equipo")
    public ResponseEntity<ApiResponse<EquipoDTO>> createEquipo(@Valid @RequestBody CreateEquipoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Equipo creado", equipoService.createEquipo(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @Operation(summary = "Actualizar equipo")
    public ResponseEntity<ApiResponse<EquipoDTO>> updateEquipo(@PathVariable Long id,
            @Valid @RequestBody UpdateEquipoRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Equipo actualizado", equipoService.updateEquipo(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar equipo")
    public ResponseEntity<ApiResponse<Void>> deleteEquipo(@PathVariable Long id) {
        equipoService.deleteEquipo(id);
        return ResponseEntity.ok(ApiResponse.success("Equipo eliminado", null));
    }
}
