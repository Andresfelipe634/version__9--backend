package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionLecheResponseDTO {
    private Long id;
    private Long bovinoId;
    private String numeroArete;
    private String bovinoNombre;
    private LocalDate fechaPesaje;
    private BigDecimal litrosManana;
    private BigDecimal litrosTarde;
    private BigDecimal litrosTotal;
    private String calidadObservaciones;
    private LocalDateTime createdAt;
}
