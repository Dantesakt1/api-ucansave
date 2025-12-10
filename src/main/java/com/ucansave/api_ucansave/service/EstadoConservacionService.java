package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.EstadoConservacion;
import com.ucansave.api_ucansave.repository.EstadoConservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EstadoConservacionService {

    @Autowired
    private EstadoConservacionRepository estadoConservacionRepository;

    public List<EstadoConservacion> getAllEstadoConservacion() {
        return estadoConservacionRepository.findAll();
    }

    public EstadoConservacion saveEstadoConservacion(EstadoConservacion ec) {
        return estadoConservacionRepository.save(ec);
    }

    public Optional<EstadoConservacion> getEstadoConservacionById(Long id) {
        return estadoConservacionRepository.findById(id);
    }

    public void deleteEstadoConservacion(Long id) {
        estadoConservacionRepository.deleteById(id);
    }
}
