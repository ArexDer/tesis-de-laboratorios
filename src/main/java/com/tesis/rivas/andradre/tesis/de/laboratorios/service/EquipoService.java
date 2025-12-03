package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateEquipoRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.UpdateEquipoRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.EquipoDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Equipo;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Laboratorio;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.ResourceNotFoundException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.EquipoRepository;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.LaboratorioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final LaboratorioRepository laboratorioRepository;

    @Transactional(readOnly = true)
    public Page<EquipoDTO> getAllEquipos(Pageable pageable) {
        return equipoRepository.findAll(pageable).map(this::convertToDTO);
    }

    @Transactional(readOnly = true)
    public EquipoDTO getEquipoById(Long id) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado con ID: " + id));
        return convertToDTO(equipo);
    }

    @Transactional
    public EquipoDTO createEquipo(CreateEquipoRequest request) {
        Laboratorio lab = laboratorioRepository.findById(request.getIdLaboratorio())
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado"));

        Equipo equipo = Equipo.builder()
                .laboratorio(lab)
                .codigoInventario(request.getCodigoInventario())
                .nombre(request.getNombre())
                .marca(request.getMarca())
                .modelo(request.getModelo())
                .estado(Equipo.Estado.DISPONIBLE)
                .fechaAdquisicion(request.getFechaAdquisicion())
                .build();

        equipo = equipoRepository.save(equipo);
        return convertToDTO(equipo);
    }

    @Transactional
    public EquipoDTO updateEquipo(Long id, UpdateEquipoRequest request) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado con ID: " + id));

        if (request.getNombre() != null)
            equipo.setNombre(request.getNombre());
        if (request.getMarca() != null)
            equipo.setMarca(request.getMarca());
        if (request.getModelo() != null)
            equipo.setModelo(request.getModelo());
        if (request.getEstado() != null)
            equipo.setEstado(request.getEstado());
        if (request.getFechaAdquisicion() != null)
            equipo.setFechaAdquisicion(request.getFechaAdquisicion());

        equipo = equipoRepository.save(equipo);
        return convertToDTO(equipo);
    }

    @Transactional
    public void deleteEquipo(Long id) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado con ID: " + id));
        equipoRepository.delete(equipo);
    }

    private EquipoDTO convertToDTO(Equipo equipo) {
        return EquipoDTO.builder()
                .idEquipo(equipo.getIdEquipo())
                .idLaboratorio(equipo.getLaboratorio().getIdLaboratorio())
                .nombreLaboratorio(equipo.getLaboratorio().getNombre())
                .codigoInventario(equipo.getCodigoInventario())
                .nombre(equipo.getNombre())
                .marca(equipo.getMarca())
                .modelo(equipo.getModelo())
                .estado(equipo.getEstado())
                .fechaAdquisicion(equipo.getFechaAdquisicion())
                .build();
    }
}
