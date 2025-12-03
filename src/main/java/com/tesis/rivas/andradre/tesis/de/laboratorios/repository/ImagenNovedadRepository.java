package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.ImagenNovedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad ImagenNovedad
 */
@Repository
public interface ImagenNovedadRepository extends JpaRepository<ImagenNovedad, Long> {

    /**
     * Buscar imágenes por novedad
     */
    List<ImagenNovedad> findByNovedad_IdNovedad(Long idNovedad);

    /**
     * Buscar imagen principal de una novedad
     */
    ImagenNovedad findByNovedad_IdNovedadAndEsPrincipalTrue(Long idNovedad);

    /**
     * Eliminar imágenes por novedad
     */
    void deleteByNovedad_IdNovedad(Long idNovedad);
}
