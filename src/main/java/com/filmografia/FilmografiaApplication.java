package com.filmografia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Clase principal de la aplicación Filmografía.
 * <p>
 * Extiende {@link SpringBootServletInitializer} para permitir el despliegue
 * tanto como JAR ejecutable (Tomcat embebido) como WAR en un Tomcat 9+ externo.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@SpringBootApplication
public class FilmografiaApplication extends SpringBootServletInitializer {

    /**
     * Configuración para despliegue en Tomcat externo (WAR).
     *
     * @param application builder de la aplicación Spring Boot
     * @return el builder configurado con la clase principal
     */
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(FilmografiaApplication.class);
    }

    /**
     * Punto de entrada principal de la aplicación.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(FilmografiaApplication.class, args);
    }
}
