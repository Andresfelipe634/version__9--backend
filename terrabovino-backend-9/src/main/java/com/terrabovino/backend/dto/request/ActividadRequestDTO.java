package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ActividadRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El título de la actividad es obligatorio")
    private String titulo;

    private String descripcion;
    private String tipoActividad;

    @NotNull(message = "La fecha programada es obligatoria")
    private LocalDate fechaProgramada;

    private String estado;
    private String prioridad;
    private String responsable;
}
