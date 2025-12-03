package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateUsuarioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.UsuarioResponseDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para gestión de usuarios (Solo ADMIN)
 */
@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios del sistema (Solo ADMIN)")
@SecurityRequirement(name = "Bearer Authentication")
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Listar todos los usuarios
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar usuarios", description = "Obtener lista paginada de todos los usuarios")
    public ResponseEntity<ApiResponse<Page<UsuarioResponseDTO>>> getAllUsuarios(
            @PageableDefault(size = 10, sort = "idUsuario", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<UsuarioResponseDTO> usuarios = usuarioService.getAllUsuarios(pageable);
        return ResponseEntity.ok(ApiResponse.success("Usuarios obtenidos exitosamente", usuarios));
    }

    /**
     * Obtener usuario por ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Obtener usuario", description = "Obtener información de un usuario por ID")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> getUsuarioById(@PathVariable Long id) {
        UsuarioResponseDTO usuario = usuarioService.getUsuarioById(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario encontrado", usuario));
    }

    /**
     * Actualizar usuario
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar usuario", description = "Actualizar información de un usuario")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> updateUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUsuarioRequest request) {
        UsuarioResponseDTO usuario = usuarioService.updateUsuario(id, request);
        return ResponseEntity.ok(ApiResponse.success("Usuario actualizado exitosamente", usuario));
    }

    /**
     * Activar/Desactivar usuario
     */
    @PutMapping("/{id}/toggle-status")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activar/Desactivar usuario", description = "Cambiar el estado activo de un usuario")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> toggleUsuarioStatus(@PathVariable Long id) {
        UsuarioResponseDTO usuario = usuarioService.toggleUsuarioStatus(id);
        return ResponseEntity.ok(ApiResponse.success("Estado del usuario actualizado", usuario));
    }

    /**
     * Eliminar usuario (soft delete)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar usuario", description = "Desactivar un usuario (soft delete)")
    public ResponseEntity<ApiResponse<Void>> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario eliminado exitosamente", null));
    }
}
