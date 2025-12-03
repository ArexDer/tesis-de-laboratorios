package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateEquipoRequest {

    @Size(max = 100)
    private String nombre;

    @Size(max = 50)
    private String marca;

    @Size(max = 50)
    private String modelo;

    private String estado;
    private LocalDate fechaAdquisicion;
}
