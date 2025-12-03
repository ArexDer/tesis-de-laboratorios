package com.tesis.rivas.andradre.tesis.de.laboratorios.controller;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.LoginRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.RegistroRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.ApiResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.LoginResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Endpoints para autenticación y registro de usuarios")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;

    /**
     * Endpoint para login
     */
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Autenticar usuario y obtener token JWT")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request, authenticationManager);
        return ResponseEntity.ok(ApiResponse.success("Login exitoso", response));
    }

    /**
     * Endpoint para registro
     */
    @PostMapping("/register")
    @Operation(summary = "Registrar usuario", description = "Crear una nueva cuenta de usuario")
    public ResponseEntity<ApiResponse<LoginResponse>> register(@Valid @RequestBody RegistroRequest request) {
        LoginResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Usuario registrado exitosamente", response));
    }

    /**
     * Endpoint para refrescar token
     */
    @PostMapping("/refresh-token")
    @Operation(summary = "Refrescar token", description = "Obtener un nuevo token de acceso usando el refresh token")
    public ResponseEntity<ApiResponse<LoginResponse>> refreshToken(@RequestParam String refreshToken) {
        LoginResponse response = authService.refreshToken(refreshToken);
        return ResponseEntity.ok(ApiResponse.success("Token refrescado exitosamente", response));
    }

    /**
     * Endpoint para logout (opcional, el cliente simplemente elimina el token)
     */
    @PostMapping("/logout")
    @Operation(summary = "Cerrar sesión", description = "Cerrar la sesión del usuario")
    public ResponseEntity<ApiResponse<Void>> logout() {
        // En JWT stateless, el logout se maneja en el cliente eliminando el token
        return ResponseEntity.ok(ApiResponse.success("Sesión cerrada exitosamente", null));
    }
}
