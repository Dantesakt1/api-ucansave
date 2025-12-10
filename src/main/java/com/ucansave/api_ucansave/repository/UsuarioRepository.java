package com.ucansave.api_ucansave.repository;

import com.ucansave.api_ucansave.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // para buscar un usuario por su email
    java.util.Optional<Usuario> findByEmail(String email);
}
