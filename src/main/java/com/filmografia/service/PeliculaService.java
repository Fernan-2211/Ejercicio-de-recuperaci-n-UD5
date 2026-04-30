package com.filmografia.service;

import com.filmografia.model.Pelicula;
import com.filmografia.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * PATRÓN FACADE: Actúa como una interfaz simplificada para un conjunto más grande 
 * de código (servicios, repositorios). Sirve para que los controladores no tengan 
 * que conocer toda la complejidad interna del sistema de datos.
 * 
 * @author Fernando Rodriguez Caro
 */
@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param peliculaRepository repositorio JPA de películas
     */
    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    /**
     * Obtiene todas las películas de la base de datos.
     *
     * @return lista completa de películas
     */
    public List<Pelicula> listarTodas() {
        return peliculaRepository.findAll();
    }

    /**
     * Busca películas por nombre de director (búsqueda parcial, sin distinción de mayúsculas).
     *
     * @param nombreDirector nombre o parte del nombre del director
     * @return lista de películas del director indicado
     */
    public List<Pelicula> buscarPorDirector(String nombreDirector) {
        return peliculaRepository.findByDirectorContainingIgnoreCase(nombreDirector);
    }

    /**
     * Obtiene una película por su identificador.
     *
     * @param id identificador de la película
     * @return Optional con la película si existe
     */
    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    /**
     * Guarda o actualiza una película en la base de datos.
     *
     * @param pelicula entidad a guardar
     * @return la película guardada con su id asignado
     */
    public Pelicula guardar(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    /**
     * Elimina una película por su identificador.
     *
     * @param id identificador de la película a eliminar
     */
    public void eliminar(Long id) {
        peliculaRepository.deleteById(id);
    }

    /**
     * Obtiene la lista de directores únicos en la base de datos.
     *
     * @return lista de nombres de directores sin duplicados
     */
    public List<String> obtenerDirectoresUnicos() {
        return peliculaRepository.findDistinctDirectors();
    }
}
