package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para respuesta de login
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String refreshToken;
    private String type = "Bearer";
    private Long idUsuario;
    private String email;
    private String nombres;
    private String apellidos;
    private String rol;
}
