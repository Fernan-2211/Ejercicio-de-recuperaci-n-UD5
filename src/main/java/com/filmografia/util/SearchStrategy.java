package com.filmografia.util;

import java.util.List;
import com.filmografia.model.Pelicula;
import com.filmografia.repository.PeliculaRepository;

/**
 * PATRÓN STRATEGY: Permite definir un conjunto de algoritmos de búsqueda 
 * que son intercambiables entre sí. El programa puede elegir qué estrategia 
 * usar en tiempo de ejecución sin cambiar el código que la utiliza.
 * 
 * @author Fernando Rodriguez Caro
 */
public interface SearchStrategy {
    List<Pelicula> search(String director, PeliculaRepository repository);
}
