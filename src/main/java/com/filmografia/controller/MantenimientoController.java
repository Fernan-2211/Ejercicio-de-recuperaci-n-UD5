package com.filmografia.controller;

import com.filmografia.model.Pelicula;
import com.filmografia.service.PeliculaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.Optional;

/**
 * Controlador MVC para el mantenimiento (CRUD) de películas.
 * <p>
 * Solo accesible para usuarios administradores autenticados.
 * Permite listar, crear, editar y eliminar películas de la base de datos.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Controller
@RequestMapping("/mantenimiento")
public class MantenimientoController {

    private final PeliculaService peliculaService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param peliculaService servicio de lógica de negocio de películas
     */
    public MantenimientoController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    /**
     * Verifica si el usuario está autenticado comprobando la sesión.
     *
     * @param session sesión HTTP
     * @return true si el usuario está logado, false en caso contrario
     */
    private boolean noEstaLogado(HttpSession session) {
        return session.getAttribute(LoginController.SESSION_USUARIO) == null;
    }

    /**
     * Muestra el listado de todas las películas con opciones de gestión.
     * <p>
     * Incluye botones para dar de alta, modificar y eliminar películas.
     * Requiere autenticación previa.
     * </p>
     *
     * @param model   modelo para pasar datos a la vista
     * @param session sesión HTTP
     * @return vista de mantenimiento o redirección al login si no está autenticado
     */
    @GetMapping
    public String listarPeliculas(Model model, HttpSession session) {
        if (noEstaLogado(session)) {
            return "redirect:/login";
        }
        model.addAttribute("peliculas", peliculaService.listarTodas());
        return "mantenimiento";
    }

    /**
     * Muestra el formulario para dar de alta una nueva película.
     *
     * @param model   modelo para pasar datos a la vista
     * @param session sesión HTTP
     * @return vista del formulario de película o redirección al login
     */
    @GetMapping("/nueva")
    public String nuevaPelicula(Model model, HttpSession session) {
        if (noEstaLogado(session)) {
            return "redirect:/login";
        }
        // PATRÓN FACTORY METHOD: Usamos nuestra factoría para crear el objeto
        model.addAttribute("pelicula", com.filmografia.util.ModelFactory.createPelicula());
        model.addAttribute("titulo", "Alta de nueva película");
        return "pelicula-form";
    }

    /**
     * Muestra el formulario de edición con los datos de una película existente.
     *
     * @param id      identificador de la película a editar
     * @param model   modelo para pasar datos a la vista
     * @param session sesión HTTP
     * @param redirectAttributes atributos flash para mensajes de error
     * @return vista del formulario pre-rellenado o redirección si no se encuentra
     */
    @GetMapping("/editar/{id}")
    public String editarPelicula(
            @PathVariable("id") Long id,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (noEstaLogado(session)) {
            return "redirect:/login";
        }

        Optional<Pelicula> pelicula = peliculaService.obtenerPorId(id);
        if (pelicula.isPresent()) {
            model.addAttribute("pelicula", pelicula.get());
            model.addAttribute("titulo", "Modificar película");
            return "pelicula-form";
        } else {
            redirectAttributes.addFlashAttribute("error", "Película no encontrada.");
            return "redirect:/mantenimiento";
        }
    }

    /**
     * Procesa el guardado de una película (alta o modificación).
     * <p>
     * Valida los datos del formulario. Si hay errores de validación,
     * vuelve a mostrar el formulario con los mensajes correspondientes.
     * </p>
     *
     * @param pelicula           entidad con los datos del formulario
     * @param bindingResult      resultado de la validación
     * @param model              modelo para la vista
     * @param session            sesión HTTP
     * @param redirectAttributes atributos flash para mensajes de éxito
     * @return redirección al listado si éxito, o formulario si hay errores
     */
    @PostMapping("/guardar")
    public String guardarPelicula(
            @Valid Pelicula pelicula,
            BindingResult bindingResult,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (noEstaLogado(session)) {
            return "redirect:/login";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("titulo",
                    pelicula.getId() == null ? "Alta de nueva película" : "Modificar película");
            return "pelicula-form";
        }

        peliculaService.guardar(pelicula);
        redirectAttributes.addFlashAttribute("exito",
                pelicula.getId() != null
                        ? "Película modificada correctamente."
                        : "Película dada de alta correctamente.");
        return "redirect:/mantenimiento";
    }

    /**
     * Elimina una película de la base de datos por su identificador.
     *
     * @param id                 identificador de la película a eliminar
     * @param session            sesión HTTP
     * @param redirectAttributes atributos flash para mensajes de feedback
     * @return redirección al listado de mantenimiento
     */
    @GetMapping("/eliminar/{id}")
    public String eliminarPelicula(
            @PathVariable("id") Long id,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (noEstaLogado(session)) {
            return "redirect:/login";
        }

        peliculaService.eliminar(id);
        redirectAttributes.addFlashAttribute("exito", "Película eliminada correctamente.");
        return "redirect:/mantenimiento";
    }
}
