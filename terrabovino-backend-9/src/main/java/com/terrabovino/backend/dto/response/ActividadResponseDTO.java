package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActividadResponseDTO {
    private Long id;
    private Long fincaId;
    private String titulo;
    private String descripcion;
    private String tipoActividad;
    private LocalDate fechaProgramada;
    private String estado;
    private String prioridad;
    private String responsable;
}
