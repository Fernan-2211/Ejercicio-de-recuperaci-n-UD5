package com.filmografia.controller;

import com.filmografia.model.Usuario;
import com.filmografia.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.util.Optional;

/**
 * Controlador MVC para la autenticación y registro de administradores.
 * <p>
 * Gestiona el login, logout y registro de nuevos usuarios administradores.
 * Almacena la información del usuario autenticado en la sesión HTTP.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Controller
public class LoginController {

    /** Clave de sesión para el usuario autenticado. */
    public static final String SESSION_USUARIO = "usuarioLogado";

    private final UsuarioService usuarioService;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param usuarioService servicio de gestión de usuarios
     */
    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Muestra el formulario de login.
     *
     * @return nombre de la vista "login"
     */
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    /**
     * Procesa el intento de autenticación.
     * <p>
     * Si las credenciales son correctas, guarda el usuario en sesión
     * y muestra la página de éxito. Si son incorrectas, muestra un error.
     * </p>
     *
     * @param login   nombre de usuario introducido
     * @param clave   contraseña introducida
     * @param model   modelo para pasar datos a la vista
     * @param session sesión HTTP
     * @return vista de éxito o de error según el resultado
     */
    @PostMapping("/autenticar")
    public String autenticar(
            @RequestParam("login") String login,
            @RequestParam("clave") String clave,
            Model model,
            HttpSession session) {

        // Validación básica
        if (login == null || login.trim().isEmpty() || clave == null || clave.trim().isEmpty()) {
            model.addAttribute("error", "Debes rellenar ambos campos.");
            return "login";
        }

        // Intentar autenticación contra la base de datos (JDBC a través de JPA)
        Optional<Usuario> usuario = usuarioService.autenticar(login.trim(), clave.trim());

        if (usuario.isPresent()) {
            // Login correcto: guardar en sesión
            session.setAttribute(SESSION_USUARIO, usuario.get());
            model.addAttribute("usuario", usuario.get());
            return "login-exito";
        } else {
            // Login incorrecto
            model.addAttribute("error", "Credenciales incorrectas. El usuario o la clave no son válidos.");
            return "login-error";
        }
    }

    /**
     * Cierra la sesión del usuario y redirige al inicio.
     *
     * @param session sesión HTTP a invalidar
     * @return redirección a la página de inicio
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    /**
     * Muestra el formulario de registro de nuevos administradores.
     * Solo accesible si el usuario está autenticado.
     *
     * @param session sesión HTTP
     * @return vista de registro o redirección al login si no está autenticado
     */
    @GetMapping("/registro")
    public String mostrarRegistro(HttpSession session) {
        if (session.getAttribute(SESSION_USUARIO) == null) {
            return "redirect:/login";
        }
        return "registro";
    }

    /**
     * Procesa el registro de un nuevo usuario administrador.
     *
     * @param login              nombre de usuario del nuevo admin
     * @param clave              contraseña del nuevo admin
     * @param session            sesión HTTP (debe estar autenticado)
     * @param redirectAttributes atributos flash para mensajes de feedback
     * @return redirección a la página de éxito con mensaje
     */
    @PostMapping("/registro")
    public String registrar(
            @RequestParam("login") String login,
            @RequestParam("clave") String clave,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // Verificar que el usuario está autenticado
        if (session.getAttribute(SESSION_USUARIO) == null) {
            return "redirect:/login";
        }

        // Validación
        if (login == null || login.trim().isEmpty() || clave == null || clave.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("registroError", "Ambos campos son obligatorios.");
            return "redirect:/registro";
        }

        // Intentar registro
        boolean exito = usuarioService.registrar(login.trim(), clave.trim());

        if (exito) {
            redirectAttributes.addFlashAttribute("registroExito",
                    "Usuario \"" + login.trim() + "\" registrado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("registroError",
                    "El usuario \"" + login.trim() + "\" ya existe.");
        }

        return "redirect:/registro";
    }
}
