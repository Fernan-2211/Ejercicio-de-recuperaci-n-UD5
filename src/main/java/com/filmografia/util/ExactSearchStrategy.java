package com.filmografia.util;

import java.util.List;
import com.filmografia.model.Pelicula;
import com.filmografia.repository.PeliculaRepository;

/**
 * Implementación concreta del patrón Strategy para búsqueda exacta.
 * 
 * @author Fernando Rodriguez Caro
 */
public class ExactSearchStrategy implements SearchStrategy {
    @Override
    public List<Pelicula> search(String director, PeliculaRepository repository) {
        return repository.findByDirector(director);
    }
}
