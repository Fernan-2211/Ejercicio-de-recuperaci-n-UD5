package com.filmografia.repository;

import com.filmografia.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para la entidad {@link Usuario}.
 * <p>
 * Gestiona el acceso a datos de la tabla {@code usuario}
 * para la autenticación de administradores.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su nombre de login.
     *
     * @param login nombre de usuario a buscar
     * @return Optional con el usuario si existe
     */
    Optional<Usuario> findByLogin(String login);

    /**
     * Comprueba si ya existe un usuario con ese login.
     *
     * @param login nombre de usuario a comprobar
     * @return true si existe, false en caso contrario
     */
    boolean existsByLogin(String login);
}
