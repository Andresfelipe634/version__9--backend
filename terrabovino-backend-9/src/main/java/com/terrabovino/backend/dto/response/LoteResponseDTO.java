package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteResponseDTO {
    private Long id;
    private Long fincaId;
    private String nombre;
    private String proposito;
    private String descripcion;
    private LocalDateTime createdAt;
}
