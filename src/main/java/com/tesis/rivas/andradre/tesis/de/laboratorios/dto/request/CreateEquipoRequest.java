package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateEquipoRequest {

    @NotNull(message = "El ID del laboratorio es obligatorio")
    private Long idLaboratorio;

    @NotBlank(message = "El código de inventario es obligatorio")
    @Size(max = 50)
    private String codigoInventario;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String nombre;

    @Size(max = 50)
    private String marca;

    @Size(max = 50)
    private String modelo;

    private LocalDate fechaAdquisicion;
}
