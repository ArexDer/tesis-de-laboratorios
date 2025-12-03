package com.tesis.rivas.andradre.tesis.de.laboratorios.service;

import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request.CreateRegistroRequest;
import com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response.RegistroUsoDTO;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Laboratorio;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.RegistroUso;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.BusinessException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.exception.ResourceNotFoundException;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.LaboratorioRepository;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.RegistroUsoRepository;
import com.tesis.rivas.andradre.tesis.de.laboratorios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class RegistroUsoService {

    private final RegistroUsoRepository registroUsoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LaboratorioRepository laboratorioRepository;

    @Transactional(readOnly = true)
    public Page<RegistroUsoDTO> getAllRegistros(Pageable pageable) {
        return registroUsoRepository.findAll(pageable).map(this::convertToDTO);
    }

    @Transactional(readOnly = true)
    public Page<RegistroUsoDTO> getRegistrosByUsuario(Long idUsuario, Pageable pageable) {
        return registroUsoRepository.findByUsuario_IdUsuario(idUsuario, pageable).map(this::convertToDTO);
    }

    @Transactional
    public RegistroUsoDTO createRegistroEntrada(Long idUsuario, CreateRegistroRequest request) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Laboratorio lab = laboratorioRepository.findById(request.getIdLaboratorio())
                .orElseThrow(() -> new ResourceNotFoundException("Laboratorio no encontrado"));

        RegistroUso registro = RegistroUso.builder()
                .usuario(usuario)
                .laboratorio(lab)
                .fecha(LocalDate.now())
                .horaEntrada(LocalTime.now())
                .observacion(request.getObservacion())
                .build();

        registro = registroUsoRepository.save(registro);
        return convertToDTO(registro);
    }

    @Transactional
    public RegistroUsoDTO registrarSalida(Long idRegistro) {
        RegistroUso registro = registroUsoRepository.findById(idRegistro)
                .orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado"));

        if (registro.getHoraSalida() != null) {
            throw new BusinessException("Este registro ya tiene hora de salida registrada");
        }

        registro.setHoraSalida(LocalTime.now());
        registro = registroUsoRepository.save(registro);
        return convertToDTO(registro);
    }

    private RegistroUsoDTO convertToDTO(RegistroUso registro) {
        return RegistroUsoDTO.builder()
                .idRegistro(registro.getIdRegistro())
                .idUsuario(registro.getUsuario().getIdUsuario())
                .nombreUsuario(registro.getUsuario().getNombres() + " " + registro.getUsuario().getApellidos())
                .idLaboratorio(registro.getLaboratorio().getIdLaboratorio())
                .nombreLaboratorio(registro.getLaboratorio().getNombre())
                .fecha(registro.getFecha())
                .horaEntrada(registro.getHoraEntrada())
                .horaSalida(registro.getHoraSalida())
                .observacion(registro.getObservacion())
                .build();
    }
}
