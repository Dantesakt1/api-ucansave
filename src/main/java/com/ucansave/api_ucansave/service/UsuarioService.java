package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Usuario;
import com.ucansave.api_ucansave.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    // Inyectamos el codificador que definimos en la configuración
    private org.springframework.security.crypto.password.PasswordEncoder codificadorContrasena;

    public List<Usuario> getAllUsuario() {
        return usuarioRepository.findAll();
    }

    public Usuario saveUsuario(Usuario user) {
        // Encriptamos la contraseña
        user.setPasswordHash(codificadorContrasena.encode(user.getPasswordHash()));

        if (user.getFechaRegistro() == null) {
            user.setFechaRegistro(java.time.OffsetDateTime.now());
        }
        return usuarioRepository.save(user);
    }

    public Optional<Usuario> getUsuarioById(Long id) {
        return usuarioRepository.findById(id);
    }

    public void deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}