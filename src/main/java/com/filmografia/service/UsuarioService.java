package com.filmografia.service;

import com.filmografia.model.Usuario;
import com.filmografia.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio de lógica de negocio para la gestión de usuarios administradores.
 * <p>
 * Encapsula la autenticación y el registro de usuarios,
 * accediendo a la base de datos mediante {@link UsuarioRepository}.
 * </p>
 *
 * @author Fernando Rodriguez Caro
 * @version 1.0.0
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param usuarioRepository repositorio JPA de usuarios
     */
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Autentica un usuario comprobando login y clave contra la base de datos.
     *
     * @param login nombre de usuario
     * @param clave contraseña introducida
     * @return Optional con el usuario si las credenciales son correctas, vacío si no
     */
    public Optional<Usuario> autenticar(String login, String clave) {
        Optional<Usuario> usuario = usuarioRepository.findByLogin(login);
        // Verificamos que el usuario exista y la clave coincida
        if (usuario.isPresent() && usuario.get().getClave().equals(clave)) {
            return usuario;
        }
        return Optional.empty();
    }

    /**
     * Registra un nuevo usuario administrador en la base de datos.
     *
     * @param login nombre de usuario (debe ser único)
     * @param clave contraseña
     * @return true si el registro fue exitoso, false si el login ya existe
     */
    public boolean registrar(String login, String clave) {
        // Comprobar si ya existe un usuario con ese login
        if (usuarioRepository.existsByLogin(login)) {
            return false;
        }
        // Usamos el PATRÓN BUILDER que implementamos en el modelo
        Usuario nuevo = new Usuario.Builder()
                .login(login)
                .clave(clave)
                .build();
        usuarioRepository.save(nuevo);
        return true;
    }
}
