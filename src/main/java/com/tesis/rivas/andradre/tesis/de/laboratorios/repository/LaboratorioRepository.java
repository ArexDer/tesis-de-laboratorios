package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Laboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Laboratorio
 */
@Repository
public interface LaboratorioRepository extends JpaRepository<Laboratorio, Long> {

    /**
     * Buscar laboratorio por nombre
     */
    Optional<Laboratorio> findByNombre(String nombre);

    /**
     * Verificar si existe un laboratorio con el nombre
     */
    boolean existsByNombre(String nombre);

    /**
     * Buscar laboratorios activos
     */
    List<Laboratorio> findByActivoTrue();

    /**
     * Buscar laboratorios por ubicación
     */
    List<Laboratorio> findByUbicacionContainingIgnoreCase(String ubicacion);

    /**
     * Buscar laboratorios con capacidad mayor o igual a un valor
     */
    @Query("SELECT l FROM Laboratorio l WHERE l.capacidadEquipos >= :capacidad AND l.activo = true")
    List<Laboratorio> findByCapacidadMinima(Integer capacidad);
}
