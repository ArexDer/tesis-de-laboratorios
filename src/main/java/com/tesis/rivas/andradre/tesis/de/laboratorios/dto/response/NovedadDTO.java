package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NovedadDTO {
    private Long idNovedad;
    private Long idUsuario;
    private String nombreUsuario;
    private Long idLaboratorio;
    private String nombreLaboratorio;
    private Long idEquipo;
    private String nombreEquipo;
    private String titulo;
    private String descripcion;
    private String estado;
    private LocalDateTime fechaReporte;
    private LocalDateTime fechaSolucion;
    private Integer prioridad;
    private List<String> imagenes;
}
