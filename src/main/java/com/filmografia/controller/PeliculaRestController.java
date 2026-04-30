package com.filmografia.controller;

import com.filmografia.model.Pelicula;
import com.filmografia.service.PeliculaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para exponer las operaciones de películas como API.
 * <p>
 * Permite a aplicaciones cliente consumir los servicios de la lógica de negocio
 * mediante peticiones HTTP estándar (GET, POST, PUT, DELETE).
 * Todas las rutas están bajo el prefijo {@code /api/peliculas}.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/peliculas")
public class PeliculaRestController {

    private final PeliculaService peliculaService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param peliculaService servicio de lógica de negocio de películas
     */
    public PeliculaRestController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    /**
     * Obtiene el listado completo de películas.
     *
     * @return lista de todas las películas en formato JSON
     */
    @GetMapping
    public List<Pelicula> listarTodas() {
        return peliculaService.listarTodas();
    }

    /**
     * Obtiene una película por su identificador.
     *
     * @param id identificador de la película
     * @return la película si existe (200 OK), o 404 Not Found si no
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {
        Optional<Pelicula> pelicula = peliculaService.obtenerPorId(id);
        return pelicula.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Busca películas por nombre de director.
     *
     * @param nombre nombre o parte del nombre del director
     * @return lista de películas del director indicado
     */
    @GetMapping("/director/{nombre}")
    public List<Pelicula> buscarPorDirector(@PathVariable String nombre) {
        return peliculaService.buscarPorDirector(nombre);
    }

    /**
     * Obtiene la lista de directores únicos registrados en la base de datos.
     *
     * @return lista de nombres de directores sin duplicados
     */
    @GetMapping("/directores")
    public List<String> listarDirectores() {
        return peliculaService.obtenerDirectoresUnicos();
    }

    /**
     * Crea una nueva película en la base de datos.
     *
     * @param pelicula datos de la nueva película (JSON)
     * @return la película creada con su id asignado (201 Created)
     */
    @PostMapping
    public ResponseEntity<Pelicula> crear(@Valid @RequestBody Pelicula pelicula) {
        pelicula.setId(null); // Asegurar que se crea nueva
        Pelicula guardada = peliculaService.guardar(pelicula);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    /**
     * Actualiza una película existente.
     *
     * @param id       identificador de la película a actualizar
     * @param pelicula datos actualizados (JSON)
     * @return la película actualizada (200 OK), o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Pelicula pelicula) {

        Optional<Pelicula> existente = peliculaService.obtenerPorId(id);
        if (existente.isPresent()) {
            pelicula.setId(id);
            Pelicula actualizada = peliculaService.guardar(pelicula);
            return ResponseEntity.ok(actualizada);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Elimina una película por su identificador.
     *
     * @param id identificador de la película a eliminar
     * @return 204 No Content si se eliminó, 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Pelicula> existente = peliculaService.obtenerPorId(id);
        if (existente.isPresent()) {
            peliculaService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
