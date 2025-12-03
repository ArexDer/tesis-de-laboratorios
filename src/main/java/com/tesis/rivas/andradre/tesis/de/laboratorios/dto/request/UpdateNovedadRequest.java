package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNovedadRequest {

    @Size(max = 200)
    private String titulo;

    private String descripcion;
    private String estado;

    @Min(1)
    @Max(5)
    private Integer prioridad;
}
