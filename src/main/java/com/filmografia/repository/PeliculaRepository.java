package com.filmografia.repository;

import com.filmografia.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio Spring Data JPA para la entidad {@link Pelicula}.
 * <p>
 * Proporciona operaciones CRUD automáticas y consultas personalizadas
 * sobre la tabla {@code pelicula}.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    /**
     * Busca películas por nombre exacto del director.
     *
     * @param director nombre exacto del director
     * @return lista de películas del director
     */
    List<Pelicula> findByDirector(String director);

    /**
     * Busca películas cuyo director contenga el texto indicado (sin distinguir mayúsculas).
     *
     * @param director nombre o parte del nombre del director
     * @return lista de películas que coinciden con el criterio
     */
    List<Pelicula> findByDirectorContainingIgnoreCase(String director);

    /**
     * Obtiene la lista de nombres de directores únicos en la base de datos.
     *
     * @return lista de nombres de directores sin duplicados
     */
    @Query("SELECT DISTINCT p.director FROM Pelicula p ORDER BY p.director")
    List<String> findDistinctDirectors();
}
