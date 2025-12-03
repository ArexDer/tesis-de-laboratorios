package com.tesis.rivas.andradre.tesis.de.laboratorios.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad ImagenNovedad - Representa las imágenes asociadas a novedades
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "imagen_novedad", indexes = {
        @Index(name = "idx_imagen_novedad", columnList = "id_novedad")
})
public class ImagenNovedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen")
    private Long idImagen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_novedad", nullable = false)
    private Novedad novedad;

    @Column(name = "nombre_archivo", nullable = false, length = 255)
    private String nombreArchivo;

    @Column(name = "url_imagen", nullable = false, length = 500)
    private String urlImagen;

    @Column(name = "tipo_mime", length = 50)
    private String tipoMime;

    @Column(name = "tamano_bytes")
    private Integer tamanoBytes;

    @Column(name = "es_principal")
    private Boolean esPrincipal = false;

    @Column(name = "uploaded_at", updatable = false)
    private LocalDateTime uploadedAt;

    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
    }
}
