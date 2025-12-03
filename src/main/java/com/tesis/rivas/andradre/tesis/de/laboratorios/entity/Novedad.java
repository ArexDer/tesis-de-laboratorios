package com.tesis.rivas.andradre.tesis.de.laboratorios.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Novedad - Representa reportes de novedades e incidencias
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "novedad", indexes = {
        @Index(name = "idx_novedad_usuario", columnList = "id_usuario"),
        @Index(name = "idx_novedad_laboratorio", columnList = "id_laboratorio"),
        @Index(name = "idx_novedad_estado", columnList = "estado"),
        @Index(name = "idx_novedad_fecha", columnList = "fecha_reporte"),
        @Index(name = "idx_novedad_prioridad", columnList = "prioridad")
})
public class Novedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_novedad")
    private Long idNovedad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_laboratorio", nullable = false)
    private Laboratorio laboratorio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoNovedad estado = EstadoNovedad.PENDIENTE;

    @Column(name = "fecha_reporte", updatable = false)
    private LocalDateTime fechaReporte;

    @Column(name = "fecha_solucion")
    private LocalDateTime fechaSolucion;

    @Column(name = "prioridad")
    private Integer prioridad = 3;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "novedad", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ImagenNovedad> imagenes = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        fechaReporte = LocalDateTime.now();
    }

    /**
     * Enum para estados de novedad
     */
    public enum EstadoNovedad {
        PENDIENTE,
        EN_PROCESO,
        SOLUCIONADA
    }
}
