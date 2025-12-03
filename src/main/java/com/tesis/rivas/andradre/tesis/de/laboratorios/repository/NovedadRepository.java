package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Novedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio para la entidad Novedad
 */
@Repository
public interface NovedadRepository extends JpaRepository<Novedad, Long> {

    /**
     * Buscar novedades por estado
     */
    List<Novedad> findByEstado(Novedad.EstadoNovedad estado);

    /**
     * Buscar novedades por usuario
     */
    List<Novedad> findByUsuario_IdUsuario(Long idUsuario);

    /**
     * Buscar novedades por laboratorio
     */
    List<Novedad> findByLaboratorio_IdLaboratorio(Long idLaboratorio);

    /**
     * Buscar novedades por equipo
     */
    List<Novedad> findByEquipo_IdEquipo(Long idEquipo);

    /**
     * Buscar novedades por prioridad
     */
    List<Novedad> findByPrioridad(Integer prioridad);

    /**
     * Buscar novedades por estado y laboratorio
     */
    List<Novedad> findByEstadoAndLaboratorio_IdLaboratorio(Novedad.EstadoNovedad estado, Long idLaboratorio);

    /**
     * Buscar novedades por rango de fechas
     */
    List<Novedad> findByFechaReporteBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    /**
     * Buscar novedades ordenadas por prioridad y fecha
     */
    List<Novedad> findByEstadoOrderByPrioridadDescFechaReporteDesc(Novedad.EstadoNovedad estado);

    /**
     * Contar novedades por estado
     */
    long countByEstado(Novedad.EstadoNovedad estado);

    /**
     * Contar novedades por laboratorio
     */
    long countByLaboratorio_IdLaboratorio(Long idLaboratorio);

    /**
     * Obtener novedades pendientes con alta prioridad
     */
    @Query("SELECT n FROM Novedad n WHERE n.estado = 'PENDIENTE' AND n.prioridad >= :prioridadMinima ORDER BY n.prioridad DESC, n.fechaReporte ASC")
    List<Novedad> findNovedadesPendientesAltaPrioridad(@Param("prioridadMinima") Integer prioridadMinima);

    /**
     * Obtener estadísticas de novedades por estado
     */
    @Query("SELECT n.estado, COUNT(n) FROM Novedad n GROUP BY n.estado")
    List<Object[]> getEstadisticasPorEstado();
}
