package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LaboratorioDTO {
    private Long idLaboratorio;
    private String nombre;
    private String ubicacion;
    private Integer capacidadEquipos;
    private String descripcion;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private Boolean activo;
}
