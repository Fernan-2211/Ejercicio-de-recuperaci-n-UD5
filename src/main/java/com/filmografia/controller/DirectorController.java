package com.filmografia.controller;

import com.filmografia.model.Pelicula;
import com.filmografia.service.PeliculaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador MVC para la consulta de directores de cine.
 * <p>
 * Gestiona el flujo completo de búsqueda de películas por director:
 * formulario de consulta → resultados → historial de directores consultados.
 * Utiliza la sesión HTTP para mantener el historial de búsquedas.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Controller
public class DirectorController {

    /** Clave de sesión para almacenar el historial de directores consultados. */
    private static final String SESSION_DIRECTORES = "directoresConsultados";

    private final PeliculaService peliculaService;
    private final com.filmografia.repository.PeliculaRepository peliculaRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param peliculaService servicio de lógica de negocio de películas
     * @param peliculaRepository repositorio de películas
     */
    public DirectorController(PeliculaService peliculaService, com.filmografia.repository.PeliculaRepository peliculaRepository) {
        this.peliculaService = peliculaService;
        this.peliculaRepository = peliculaRepository;
    }

    /**
     * Muestra el formulario de consulta de directores.
     *
     * @return nombre de la vista "consulta"
     */
    @GetMapping("/consultar")
    public String mostrarFormulario() {
        return "consulta";
    }

    /**
     * Procesa la búsqueda de películas por director.
     * <p>
     * Valida el nombre introducido, busca las películas en la base de datos
     * y almacena el nombre del director en la sesión para el historial.
     * </p>
     *
     * @param nombreDirector nombre del director a buscar
     * @param model          modelo para pasar datos a la vista
     * @param session        sesión HTTP para el historial
     * @return vista de resultados o formulario con error si no se encuentra
     */
    @PostMapping("/buscar")
    public String buscarDirector(
            @RequestParam("director") String nombreDirector,
            Model model,
            HttpSession session) {

        // Validar que el campo no esté vacío
        if (nombreDirector == null || nombreDirector.trim().isEmpty()) {
            model.addAttribute("error", "Debes introducir el nombre de un director.");
            return "consulta";
        }

        String nombreLimpio = nombreDirector.trim();

        // PATRÓN STRATEGY: Seleccionamos la estrategia de búsqueda.
        // En un caso real, esto podría venir de una configuración o un combo en la web.
        com.filmografia.util.SearchStrategy strategy = new com.filmografia.util.ExactSearchStrategy();
        
        // El controlador no sabe CÓMO se busca, solo delega en la estrategia.
        // Nota: Pasamos el repositorio directamente para simplificar el ejemplo de clase.
        // En una app real lo ideal sería inyectar el repositorio en la estrategia.
        // Necesitaremos el repositorio aquí o usar el servicio. Usaremos el repositorio.
        List<Pelicula> peliculas = strategy.search(nombreLimpio, peliculaRepository);

        if (peliculas.isEmpty()) {
            // Director no encontrado: informar y mostrar formulario de nuevo
            model.addAttribute("error",
                    "No se encontraron películas del director \"" + nombreLimpio + "\". Inténtalo de nuevo.");
            return "consulta";
        }

        // Guardar el director en el historial de la sesión
        @SuppressWarnings("unchecked")
        List<String> historial = (List<String>) session.getAttribute(SESSION_DIRECTORES);
        if (historial == null) {
            historial = new ArrayList<>();
        }
        // Evitar duplicados en el historial
        if (!historial.contains(nombreLimpio)) {
            historial.add(nombreLimpio);
        }
        session.setAttribute(SESSION_DIRECTORES, historial);

        // Pasar resultados a la vista
        model.addAttribute("director", nombreLimpio);
        model.addAttribute("peliculas", peliculas);
        return "resultados";
    }

    /**
     * Muestra el historial de directores consultados durante la sesión actual.
     * <p>
     * Se accede pulsando el botón "Finalizar" en la página de resultados.
     * Desde aquí se puede volver al formulario (con nueva sesión) o al inicio.
     * </p>
     *
     * @param model   modelo para pasar datos a la vista
     * @param session sesión HTTP con el historial
     * @return nombre de la vista "directores-consultados"
     */
    @GetMapping("/finalizar")
    public String finalizarConsultas(Model model, HttpSession session) {
        @SuppressWarnings("unchecked")
        List<String> historial = (List<String>) session.getAttribute(SESSION_DIRECTORES);
        model.addAttribute("directores", historial != null ? historial : new ArrayList<>());
        return "directores-consultados";
    }

    /**
     * Inicia una nueva sesión de consultas.
     * <p>
     * Invalida la sesión actual (borrando el historial) y redirige
     * al formulario de consulta para empezar de cero.
     * </p>
     *
     * @param session sesión HTTP a invalidar
     * @return redirección al formulario de consulta
     */
    @GetMapping("/nueva-sesion")
    public String nuevaSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/consultar";
    }
}
