package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateUsuarioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.UsuarioResponseDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.ResourceNotFoundException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio para gestión de usuarios
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Listar todos los usuarios con paginación
     */
    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> getAllUsuarios(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    /**
     * Obtener usuario por ID
     */
    @Transactional(readOnly = true)
    public UsuarioResponseDTO getUsuarioById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        return convertToDTO(usuario);
    }

    /**
     * Actualizar usuario
     */
    @Transactional
    public UsuarioResponseDTO updateUsuario(Long id, UpdateUsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        if (request.getNombres() != null) {
            usuario.setNombres(request.getNombres());
        }
        if (request.getApellidos() != null) {
            usuario.setApellidos(request.getApellidos());
        }
        if (request.getEmail() != null) {
            usuario.setEmail(request.getEmail());
        }
        if (request.getRol() != null) {
            usuario.setRol(request.getRol());
        }
        if (request.getActivo() != null) {
            usuario.setActivo(request.getActivo());
        }

        usuario = usuarioRepository.save(usuario);
        return convertToDTO(usuario);
    }

    /**
     * Activar/Desactivar usuario
     */
    @Transactional
    public UsuarioResponseDTO toggleUsuarioStatus(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setActivo(!usuario.getActivo());
        usuario = usuarioRepository.save(usuario);
        return convertToDTO(usuario);
    }

    /**
     * Eliminar usuario (soft delete)
     */
    @Transactional
    public void deleteUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    /**
     * Convertir entidad a DTO
     */
    private UsuarioResponseDTO convertToDTO(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .idUsuario(usuario.getIdUsuario())
                .cedula(usuario.getCedula())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .email(usuario.getEmail())
                .rol(usuario.getRol().name())
                .activo(usuario.getActivo())
                .createdAt(usuario.getCreatedAt())
                .build();
    }
}
