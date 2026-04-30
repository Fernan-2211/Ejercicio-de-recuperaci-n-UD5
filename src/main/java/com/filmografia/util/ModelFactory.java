package com.filmografia.util;

import com.filmografia.model.Pelicula;
import com.filmografia.model.Usuario;

/**
 * PATRÓN FACTORY METHOD: Proporciona una forma de crear objetos sin especificar 
 * la clase exacta del objeto que se creará, centralizando la creación en un solo punto
 * para facilitar el mantenimiento y la escalabilidad.
 * 
 * @author Fernando Rodriguez Caro
 */
public class ModelFactory {

    public static Pelicula createPelicula() {
        return new Pelicula();
    }

    public static Usuario createUsuario() {
        return new Usuario();
    }
}
