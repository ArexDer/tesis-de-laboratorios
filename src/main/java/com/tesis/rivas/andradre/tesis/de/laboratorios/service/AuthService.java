package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.LoginRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.RegistroRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.LoginResponse;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.BusinessException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.UsuarioRepository;
import com.tesis.rivas.andradre.tesis.de.laboratorios.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de autenticación y gestión de usuarios
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Registrar un nuevo usuario
     */
    @Transactional
    public LoginResponse register(RegistroRequest request) {
        // Validar que el email no esté registrado
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("El email ya está registrado");
        }

        // Validar que la cédula no esté registrada
        if (usuarioRepository.existsByCedula(request.getCedula())) {
            throw new BusinessException("La cédula ya está registrada");
        }

        // Crear el usuario
        Usuario usuario = Usuario.builder()
                .cedula(request.getCedula())
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol())
                .activo(true)
                .build();

        usuario = usuarioRepository.save(usuario);

        // Generar tokens
        String token = jwtUtil.generateToken(usuario);
        String refreshToken = jwtUtil.generateRefreshToken(usuario);

        return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .idUsuario(usuario.getIdUsuario())
                .email(usuario.getEmail())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .rol(usuario.getRol().name())
                .build();
    }

    /**
     * Autenticar un usuario
     * AuthenticationManager se inyecta como parámetro para evitar dependencia
     * circular
     */
    public LoginResponse login(LoginRequest request, AuthenticationManager authenticationManager) {
        // Autenticar con Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        // Obtener el usuario
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // Verificar que el usuario esté activo
        if (!usuario.getActivo()) {
            throw new BusinessException("El usuario está inactivo");
        }

        // Generar tokens
        String token = jwtUtil.generateToken(usuario);
        String refreshToken = jwtUtil.generateRefreshToken(usuario);

        return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .idUsuario(usuario.getIdUsuario())
                .email(usuario.getEmail())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .rol(usuario.getRol().name())
                .build();
    }

    /**
     * Refrescar el token de acceso
     */
    public LoginResponse refreshToken(String refreshToken) {
        String email = jwtUtil.extractUsername(refreshToken);
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        if (!jwtUtil.isTokenValid(refreshToken, usuario)) {
            throw new BusinessException("Token de refresco inválido");
        }

        String newToken = jwtUtil.generateToken(usuario);
        String newRefreshToken = jwtUtil.generateRefreshToken(usuario);

        return LoginResponse.builder()
                .token(newToken)
                .refreshToken(newRefreshToken)
                .idUsuario(usuario.getIdUsuario())
                .email(usuario.getEmail())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .rol(usuario.getRol().name())
                .build();
    }
}
