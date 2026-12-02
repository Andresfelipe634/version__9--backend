package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bovinos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bovino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id")
    private Lote lote;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id")
    private Potrero potrero;

    @Column(name = "numero_arete", nullable = false, length = 50)
    private String numeroArete;

    @Column(length = 100)
    private String nombre;

    @Column(nullable = false, length = 10)
    private String sexo;

    @Column(length = 50)
    private String raza;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "peso_nacimiento_kg", precision = 6, scale = 2)
    private BigDecimal pesoNacimientoKg;

    @Column(length = 50)
    private String proposito;

    @Column(name = "estado_salud", length = 50)
    private String estadoSalud;

    @Column(name = "estado_productivo", length = 50)
    private String estadoProductivo;

    @Column(name = "foto_url", length = 255)
    private String fotoUrl;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (estadoSalud == null) estadoSalud = "Sano";
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
