package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.MetodoPago;
import com.ucansave.api_ucansave.repository.MetodoPagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MetodoPagoService {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    public List<MetodoPago> getAllMetodoPago() {
        return metodoPagoRepository.findAll();
    }

    public MetodoPago saveMetodoPago(MetodoPago metodoPago) {
        return metodoPagoRepository.save(metodoPago);
    }

    public Optional<MetodoPago> getMetodoPagoById(Long id) {
        return metodoPagoRepository.findById(id);
    }

    public void deleteMetodoPago(Long id) {
        metodoPagoRepository.deleteById(id);
    }

    // Servicio para el método personalizado
    public List<MetodoPago> getMetodosPagoByUsuarioId(Long idUsuario) {
        return metodoPagoRepository.findByUsuarioIdUsuario(idUsuario);
    }
}
