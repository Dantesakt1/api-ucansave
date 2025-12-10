package com.ucansave.api_ucansave.repository;

import com.ucansave.api_ucansave.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    
    // Un método útil: buscar todas las direcciones de un usuario específico
    List<Direccion> findByUsuarioIdUsuario(Long idUsuario);
}
