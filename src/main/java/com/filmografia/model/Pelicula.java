package com.filmografia.model;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Clase que representa a una Película en el sistema.
 * Guarda los datos de las películas que vamos a consultar o gestionar.
 * 
 * @author Fernando Rodriguez Caro
 */
@Entity // Le dice a Spring que esto es una TABLA en la base de datos
@Table(name = "pelicula") // Nombre real de la tabla en la DB
public class Pelicula {

    @Id // Marca este campo como el Identificador (ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Hace que el ID sea autoincremental (1, 2, 3...)
    private Long id;

    @NotBlank(message = "El director es obligatorio") // Valida que el nombre del director no esté vacío
    @Size(max = 128, message = "El director no puede superar los 128 caracteres") // Límite de letras
    @Column(name = "director", nullable = false, length = 128) // Configura la columna en la base de datos
    private String director;

    @NotBlank(message = "El título es obligatorio") // Valida que el título no esté vacío
    @Size(max = 255, message = "El título no puede superar los 255 caracteres") // Límite de letras para el título
    @Column(name = "titulo", nullable = false, length = 255) // Configura la columna en la base de datos
    private String titulo;

    @NotNull(message = "La fecha es obligatoria") // Valida que se haya seleccionado una fecha
    @Column(name = "fecha", nullable = false) // Configura la columna en la base de datos
    private LocalDateTime fecha;

    /**
     * Constructor vacío obligatorio.
     * Sirve para que JPA pueda crear instancias de esta clase automáticamente.
     */
    public Pelicula() {

    }

    // GETTERS Y SETTERS (Para que el programa lea y escriba los datos)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    // PATRÓN BUILDER: Permite construir objetos complejos paso a paso de forma legible. 
    // Evita tener constructores con demasiados parámetros y hace el código más claro.
    public static class Builder {
        private Pelicula p = new Pelicula();
        public Builder id(Long id) { p.setId(id); return this; }
        public Builder director(String d) { p.setDirector(d); return this; }
        public Builder titulo(String t) { p.setTitulo(t); return this; }
        public Builder fecha(LocalDateTime f) { p.setFecha(f); return this; }
        public Pelicula build() { return p; }
    }
}
