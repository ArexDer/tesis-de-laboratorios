package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipoDTO {
    private Long idEquipo;
    private Long idLaboratorio;
    private String nombreLaboratorio;
    private String codigoInventario;
    private String nombre;
    private String marca;
    private String modelo;
    private String estado;
    private LocalDate fechaAdquisicion;
}
