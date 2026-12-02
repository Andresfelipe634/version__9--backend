package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PotreroRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El nombre del potrero es obligatorio")
    private String nombre;

    @Positive(message = "El área en hectáreas debe ser positiva")
    private BigDecimal areaHectareas;

    private Integer capacidadCabezas;
    private String tipoPasto;
    private String estado;
    private String observaciones;
}
