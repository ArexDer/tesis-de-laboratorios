package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateNovedadRequest {

    @NotNull(message = "El ID del laboratorio es obligatorio")
    private Long idLaboratorio;

    private Long idEquipo;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200)
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @Min(1)
    @Max(5)
    private Integer prioridad = 3;
}
