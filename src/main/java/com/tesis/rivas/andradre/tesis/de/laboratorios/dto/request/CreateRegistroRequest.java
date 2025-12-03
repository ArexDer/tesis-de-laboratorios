package com.tesis.rivas.andradre.tesis.de.laboratorios.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateRegistroRequest {

    @NotNull(message = "El ID del laboratorio es obligatorio")
    private Long idLaboratorio;

    private String observacion;
}
