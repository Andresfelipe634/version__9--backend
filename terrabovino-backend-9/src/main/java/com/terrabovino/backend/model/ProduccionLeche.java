package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "produccion_leche")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionLeche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;

    @Column(name = "fecha_pesaje", nullable = false)
    private LocalDate fechaPesaje;

    @Column(name = "litros_manana", precision = 5, scale = 2)
    private BigDecimal litrosManana;

    @Column(name = "litros_tarde", precision = 5, scale = 2)
    private BigDecimal litrosTarde;

    @Column(name = "litros_total", precision = 5, scale = 2)
    private BigDecimal litrosTotal;

    @Column(name = "calidad_observaciones", columnDefinition = "TEXT")
    private String calidadObservaciones;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
