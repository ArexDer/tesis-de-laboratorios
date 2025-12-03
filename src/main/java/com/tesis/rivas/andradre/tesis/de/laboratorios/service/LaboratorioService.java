package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateLaboratorioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateLaboratorioRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.LaboratorioDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Laboratorio;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.ResourceNotFoundException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.LaboratorioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LaboratorioService {

    private final LaboratorioRepository laboratorioRepository;

    @Transactional(readOnly = true)
    public Page<LaboratorioDTO> getAllLaboratorios(Pageable pageable) {
        return laboratorioRepository.findAll(pageable).map(this::convertToDTO);
    }

    @Transactional(readOnly = true)
    public LaboratorioDTO getLaboratorioById(Long id) {
        Laboratorio lab = laboratorioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado con ID: " + id));
        return convertToDTO(lab);
    }

    @Transactional
    public LaboratorioDTO createLaboratorio(CreateLaboratorioRequest request) {
        Laboratorio lab = Laboratorio.builder()
                .nombre(request.getNombre())
                .ubicacion(request.getUbicacion())
                .capacidadEquipos(request.getCapacidadEquipos())
                .descripcion(request.getDescripcion())
                .horarioApertura(request.getHorarioApertura())
                .horarioCierre(request.getHorarioCierre())
                .activo(true)
                .build();
        lab = laboratorioRepository.save(lab);
        return convertToDTO(lab);
    }

    @Transactional
    public LaboratorioDTO updateLaboratorio(Long id, UpdateLaboratorioRequest request) {
        Laboratorio lab = laboratorioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado con ID: " + id));

        if (request.getNombre() != null)
            lab.setNombre(request.getNombre());
        if (request.getUbicacion() != null)
            lab.setUbicacion(request.getUbicacion());
        if (request.getCapacidadEquipos() != null)
            lab.setCapacidadEquipos(request.getCapacidadEquipos());
        if (request.getDescripcion() != null)
            lab.setDescripcion(request.getDescripcion());
        if (request.getHorarioApertura() != null)
            lab.setHorarioApertura(request.getHorarioApertura());
        if (request.getHorarioCierre() != null)
            lab.setHorarioCierre(request.getHorarioCierre());
        if (request.getActivo() != null)
            lab.setActivo(request.getActivo());

        lab = laboratorioRepository.save(lab);
        return convertToDTO(lab);
    }

    @Transactional
    public void deleteLaboratorio(Long id) {
        Laboratorio lab = laboratorioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado con ID: " + id));
        lab.setActivo(false);
        laboratorioRepository.save(lab);
    }

    private LaboratorioDTO convertToDTO(Laboratorio lab) {
        return LaboratorioDTO.builder()
                .idLaboratorio(lab.getIdLaboratorio())
                .nombre(lab.getNombre())
                .ubicacion(lab.getUbicacion())
                .capacidadEquipos(lab.getCapacidadEquipos())
                .descripcion(lab.getDescripcion())
                .horarioApertura(lab.getHorarioApertura())
                .horarioCierre(lab.getHorarioCierre())
                .activo(lab.getActivo())
                .build();
    }
}
