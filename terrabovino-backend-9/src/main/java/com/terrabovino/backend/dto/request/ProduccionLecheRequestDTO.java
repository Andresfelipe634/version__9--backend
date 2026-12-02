package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProduccionLecheRequestDTO {
    @NotNull(message = "El ID del bovino es obligatorio")
    private Long bovinoId;

    @NotNull(message = "La fecha de pesaje es obligatoria")
    private LocalDate fechaPesaje;

    @PositiveOrZero(message = "Los litros de la mañana deben ser mayores o iguales a cero")
    private BigDecimal litrosManana;

    @PositiveOrZero(message = "Los litros de la tarde deben ser mayores o iguales a cero")
    private BigDecimal litrosTarde;

    private BigDecimal litrosTotal;
    private String calidadObservaciones;
}
