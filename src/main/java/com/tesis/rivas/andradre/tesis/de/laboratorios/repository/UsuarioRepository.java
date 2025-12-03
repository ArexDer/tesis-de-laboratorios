package com.tesis.rivas.andradre.tesis.de.laboratorios.repository;

import com.tesis.rivas.andradre.tesis.de.laboratorios.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Usuario
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Buscar usuario por email
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Buscar usuario por cédula
     */
    Optional<Usuario> findByCedula(String cedula);

    /**
     * Verificar si existe un usuario con el email
     */
    boolean existsByEmail(String email);

    /**
     * Verificar si existe un usuario con la cédula
     */
    boolean existsByCedula(String cedula);

    /**
     * Buscar usuarios por rol
     */
    List<Usuario> findByRol(Usuario.Rol rol);

    /**
     * Buscar usuarios activos
     */
    List<Usuario> findByActivoTrue();

    /**
     * Buscar usuarios por rol y estado activo
     */
    List<Usuario> findByRolAndActivoTrue(Usuario.Rol rol);
}
