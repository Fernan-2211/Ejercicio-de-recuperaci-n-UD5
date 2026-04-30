package com.filmografia.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * Clase que representa a un Usuario en el sistema.
 * Esta clase se encarga de guardar los datos de los administradores.
 * 
 * @author Fernando Rodriguez Caro
 */
@Entity // Esta etiqueta le dice a Java que esta clase es una TABLA de la base de datos
@Table(name = "usuario") // Aquí le decimos que la tabla se llame exactamente "usuario"
public class Usuario {

    // CAMPOS DE LA CLASE (Lo que guarda el usuario)

    @Id // Esto dice que este campo es la LLAVE PRIMARIA (el ID único)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Esto hace que el ID sea 1, 2, 3... automático
    private Long id;

    // Este campo es para el nombre de usuario (el login)
    @NotBlank(message = "El login es obligatorio") // No permite que se envíe vacío o con espacios
    @Size(max = 64, message = "El login no puede superar los 64 caracteres") // Límite de letras
    @Column(name = "login", nullable = false, unique = true, length = 64) // Configuración en la DB: No nulo y único
    private String login;

    // Este campo es para la contraseña
    @NotBlank(message = "La clave es obligatoria") // No permite que la contraseña esté en blanco
    @Size(max = 255, message = "La clave no puede superar los 255 caracteres") // Límite de letras para la clave
    @Column(name = "clave", nullable = false, length = 255) // Configuración en la DB: No nulo y tamaño 255
    private String clave;

    // CONSTRUCTORES (Para crear el objeto)

    /**
     * Constructor vacío.
     * Es obligatorio tenerlo para que Hibernate pueda crear el objeto desde la base
     * de datos.
     */
    public Usuario() {
        // No hace nada, pero es necesario que esté aquí
    }

    // MÉTODOS GETTERS Y SETTERS (Para leer y escribir los datos)
    // Sirven para que otras partes del programa puedan acceder a los campos
    // privados

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    // PATRÓN BUILDER: Sirve para crear objetos de forma flexible y legible. 
    // Es muy útil para inicializar solo los campos que necesitamos en cada momento.
    public static class Builder {
        private Usuario u = new Usuario();
        public Builder id(Long id) { u.setId(id); return this; }
        public Builder login(String l) { u.setLogin(l); return this; }
        public Builder clave(String c) { u.setClave(c); return this; }
        public Usuario build() { return u; }
    }
}
