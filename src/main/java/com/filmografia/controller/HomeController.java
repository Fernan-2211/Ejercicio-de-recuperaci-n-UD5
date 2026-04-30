package com.filmografia.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador MVC para las páginas principales de la aplicación.
 * <p>
 * Gestiona la página de inicio y la página de información general.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Controller
public class HomeController {

    /**
     * Muestra la página de inicio con los botones principales:
     * Info, Consultar directores y Login.
     *
     * @return nombre de la vista "index"
     */
    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    /**
     * Muestra la página de información general de la aplicación.
     * Incluye un enlace "volver" para regresar al inicio.
     *
     * @return nombre de la vista "info"
     */
    @GetMapping("/info")
    public String info() {
        return "info";
    }
}
