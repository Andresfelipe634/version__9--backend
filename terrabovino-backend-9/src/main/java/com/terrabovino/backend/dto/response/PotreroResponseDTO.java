package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PotreroResponseDTO {
    private Long id;
    private Long fincaId;
    private String nombre;
    private BigDecimal areaHectareas;
    private Integer capacidadCabezas;
    private String tipoPasto;
    private String estado;
    private String observaciones;
    private LocalDateTime createdAt;
}
