package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para información de usuario (sin password)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {
    private Long idUsuario;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String email;
    private String rol;
    private Boolean activo;
    private LocalDateTime createdAt;
}
