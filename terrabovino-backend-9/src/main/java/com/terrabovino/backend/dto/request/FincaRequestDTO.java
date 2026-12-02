package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FincaRequestDTO {
    @NotBlank(message = "El nombre de la finca es obligatorio")
    private String nombre;
    private String municipio;

    @Positive(message = "El área debe ser un valor positivo")
    private BigDecimal areaHectareas;

    private String proposito;
    private String responsable;
    private String estado;
}
