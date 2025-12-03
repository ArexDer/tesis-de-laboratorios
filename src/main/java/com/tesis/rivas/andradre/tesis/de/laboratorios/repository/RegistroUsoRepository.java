package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.RegistroUso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repositorio para la entidad RegistroUso
 */
@Repository
public interface RegistroUsoRepository extends JpaRepository<RegistroUso, Long> {

    /**
     * Buscar registros por usuario
     */
    List<RegistroUso> findByUsuario_IdUsuario(Long idUsuario);

    /**
     * Buscar registros por usuario con paginación
     */
    org.springframework.data.domain.Page<RegistroUso> findByUsuario_IdUsuario(Long idUsuario,
            org.springframework.data.domain.Pageable pageable);

    /**
     * Buscar registros por laboratorio
     */
    List<RegistroUso> findByLaboratorio_IdLaboratorio(Long idLaboratorio);

    /**
     * Buscar registros por fecha
     */
    List<RegistroUso> findByFecha(LocalDate fecha);

    /**
     * Buscar registros por rango de fechas
     */
    List<RegistroUso> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    /**
     * Buscar registros por usuario y rango de fechas
     */
    List<RegistroUso> findByUsuario_IdUsuarioAndFechaBetween(Long idUsuario, LocalDate fechaInicio, LocalDate fechaFin);

    /**
     * Buscar registros por laboratorio y fecha
     */
    List<RegistroUso> findByLaboratorio_IdLaboratorioAndFecha(Long idLaboratorio, LocalDate fecha);

    /**
     * Buscar registros activos (sin hora de salida)
     */
    List<RegistroUso> findByHoraSalidaIsNull();

    /**
     * Buscar registros activos por usuario
     */
    List<RegistroUso> findByUsuario_IdUsuarioAndHoraSalidaIsNull(Long idUsuario);

    /**
     * Contar registros por laboratorio y fecha
     */
    long countByLaboratorio_IdLaboratorioAndFecha(Long idLaboratorio, LocalDate fecha);

    /**
     * Obtener estadísticas de uso por laboratorio
     */
    @Query("SELECT COUNT(r) FROM RegistroUso r WHERE r.laboratorio.idLaboratorio = :idLaboratorio AND r.fecha BETWEEN :fechaInicio AND :fechaFin")
    long countUsosByLaboratorioAndFechas(@Param("idLaboratorio") Long idLaboratorio,
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin);
}
