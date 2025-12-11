package com.tesis.rivas.andradre.tesis.de.laboratorios.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad Equipo - Representa el inventario de equipos por laboratorio
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "equipo", indexes = {
        @Index(name = "idx_equipo_codigo", columnList = "codigo_inventario"),
        @Index(name = "idx_equipo_laboratorio", columnList = "id_laboratorio"),
        @Index(name = "idx_equipo_estado", columnList = "estado")
})
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Long idEquipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_laboratorio", nullable = false)
    private Laboratorio laboratorio;

    @Column(name = "codigo_inventario", unique = true, nullable = false, length = 50)
    private String codigoInventario;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre; // tipo

    @Column(name = "marca", length = 50)
    private String marca;

    @Column(name = "modelo", length = 50)
    private String modelo;

    @Column(name = "estado", length = 20)
    private String estado = "DISPONIBLE";

    @Column(name = "fecha_adquisicion")
    private LocalDate fechaAdquisicion;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    /**
     * Estados posibles de un equipo
     */
    public static class Estado {
        public static final String DISPONIBLE = "DISPONIBLE";
        public static final String EN_USO = "EN_USO";
        public static final String MANTENIMIENTO = "MANTENIMIENTO";
        public static final String FUERA_SERVICIO = "FUERA_SERVICIO";
    }
}
