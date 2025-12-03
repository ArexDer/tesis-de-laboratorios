package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateRegistroRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.RegistroUsoDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.RegistroUsoService;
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
@RequestMapping("/api/v1/registros")
@RequiredArgsConstructor
@Tag(name = "Registros de Uso", description = "Gestión de registros de uso de laboratorios")
@SecurityRequirement(name = "Bearer Authentication")
public class RegistroUsoController {

    private final RegistroUsoService registroUsoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE')")
    @Operation(summary = "Listar todos los registros")
    public ResponseEntity<ApiResponse<Page<RegistroUsoDTO>>> getAllRegistros(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity
                .ok(ApiResponse.success("Registros obtenidos", registroUsoService.getAllRegistros(pageable)));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO', 'DOCENTE') or #idUsuario == authentication.principal.idUsuario")
    @Operation(summary = "Obtener registros por usuario")
    public ResponseEntity<ApiResponse<Page<RegistroUsoDTO>>> getRegistrosByUsuario(
            @PathVariable Long idUsuario,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success("Registros del usuario obtenidos",
                registroUsoService.getRegistrosByUsuario(idUsuario, pageable)));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Registrar entrada a laboratorio")
    public ResponseEntity<ApiResponse<RegistroUsoDTO>> createRegistroEntrada(
            @AuthenticationPrincipal Usuario usuario,
            @Valid @RequestBody CreateRegistroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Entrada registrada",
                        registroUsoService.createRegistroEntrada(usuario.getIdUsuario(), request)));
    }

    @PutMapping("/{id}/salida")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Registrar salida de laboratorio")
    public ResponseEntity<ApiResponse<RegistroUsoDTO>> registrarSalida(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Salida registrada", registroUsoService.registrarSalida(id)));
    }
}
