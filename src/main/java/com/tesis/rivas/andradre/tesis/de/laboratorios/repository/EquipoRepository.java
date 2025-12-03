package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Equipo;
import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Laboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Equipo
 */
@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    /**
     * Buscar equipo por código de inventario
     */
    Optional<Equipo> findByCodigoInventario(String codigoInventario);

    /**
     * Verificar si existe un equipo con el código de inventario
     */
    boolean existsByCodigoInventario(String codigoInventario);

    /**
     * Buscar equipos por laboratorio
     */
    List<Equipo> findByLaboratorio(Laboratorio laboratorio);

    /**
     * Buscar equipos por ID de laboratorio
     */
    List<Equipo> findByLaboratorio_IdLaboratorio(Long idLaboratorio);

    /**
     * Buscar equipos por estado
     */
    List<Equipo> findByEstado(String estado);

    /**
     * Buscar equipos por laboratorio y estado
     */
    List<Equipo> findByLaboratorio_IdLaboratorioAndEstado(Long idLaboratorio, String estado);

    /**
     * Buscar equipos por nombre (búsqueda parcial)
     */
    List<Equipo> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Contar equipos por laboratorio
     */
    long countByLaboratorio_IdLaboratorio(Long idLaboratorio);
}
