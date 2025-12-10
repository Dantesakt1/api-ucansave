package com.ucansave.api_ucansave.repository;

import com.ucansave.api_ucansave.model.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Long> {
    
    // Método útil: buscar todos los métodos de pago de un usuario
    List<MetodoPago> findByUsuarioIdUsuario(Long idUsuario);
}
