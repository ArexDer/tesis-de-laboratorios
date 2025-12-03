package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateNovedadRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateNovedadRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.NovedadDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.*;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.ResourceNotFoundException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class NovedadService {

    private final NovedadRepository novedadRepository;
    private final UsuarioRepository usuarioRepository;
    private final LaboratorioRepository laboratorioRepository;
    private final EquipoRepository equipoRepository;

    @Transactional(readOnly = true)
    public Page<NovedadDTO> getAllNovedades(Pageable pageable) {
        return novedadRepository.findAll(pageable).map(this::convertToDTO);
    }

    @Transactional(readOnly = true)
    public NovedadDTO getNovedadById(Long id) {
        Novedad novedad = novedadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Novedad no encontrada con ID: " + id));
        return convertToDTO(novedad);
    }

    @Transactional
    public NovedadDTO createNovedad(Long idUsuario, CreateNovedadRequest request) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Laboratorio lab = laboratorioRepository.findById(request.getIdLaboratorio())
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado"));

        Equipo equipo = null;
        if (request.getIdEquipo() != null) {
            equipo = equipoRepository.findById(request.getIdEquipo())
                    .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado"));
        }

        Novedad novedad = Novedad.builder()
                .usuario(usuario)
                .laboratorio(lab)
                .equipo(equipo)
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .estado(Novedad.EstadoNovedad.PENDIENTE)
                .fechaReporte(LocalDateTime.now())
                .prioridad(request.getPrioridad())
                .build();

        novedad = novedadRepository.save(novedad);
        return convertToDTO(novedad);
    }

    @Transactional
    public NovedadDTO updateNovedad(Long id, UpdateNovedadRequest request) {
        Novedad novedad = novedadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Novedad no encontrada con ID: " + id));

        if (request.getTitulo() != null)
            novedad.setTitulo(request.getTitulo());
        if (request.getDescripcion() != null)
            novedad.setDescripcion(request.getDescripcion());
        if (request.getEstado() != null) {
            novedad.setEstado(Novedad.EstadoNovedad.valueOf(request.getEstado()));
            if ("SOLUCIONADA".equals(request.getEstado())) {
                novedad.setFechaSolucion(LocalDateTime.now());
            }
        }
        if (request.getPrioridad() != null)
            novedad.setPrioridad(request.getPrioridad());

        novedad = novedadRepository.save(novedad);
        return convertToDTO(novedad);
    }

    private NovedadDTO convertToDTO(Novedad novedad) {
        return NovedadDTO.builder()
                .idNovedad(novedad.getIdNovedad())
                .idUsuario(novedad.getUsuario().getIdUsuario())
                .nombreUsuario(novedad.getUsuario().getNombres() + " " + novedad.getUsuario().getApellidos())
                .idLaboratorio(novedad.getLaboratorio().getIdLaboratorio())
                .nombreLaboratorio(novedad.getLaboratorio().getNombre())
                .idEquipo(novedad.getEquipo() != null ? novedad.getEquipo().getIdEquipo() : null)
                .nombreEquipo(novedad.getEquipo() != null ? novedad.getEquipo().getNombre() : null)
                .titulo(novedad.getTitulo())
                .descripcion(novedad.getDescripcion())
                .estado(novedad.getEstado().name())
                .fechaReporte(novedad.getFechaReporte())
                .fechaSolucion(novedad.getFechaSolucion())
                .prioridad(novedad.getPrioridad())
                .imagenes(Collections.emptyList()) // TODO: Implementar gestión de imágenes
                .build();
    }
}
