package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.EstadoApadrinamiento;
import com.ucansave.api_ucansave.repository.EstadoApadrinamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EstadoApadrinamientoService {

    @Autowired
    private EstadoApadrinamientoRepository estadoApadrinamientoRepository;

    public List<EstadoApadrinamiento> getAllEstadoApadrinamiento() {
        return estadoApadrinamientoRepository.findAll();
    }

    public EstadoApadrinamiento saveEstadoApadrinamiento(EstadoApadrinamiento ea) {
        return estadoApadrinamientoRepository.save(ea);
    }

    public Optional<EstadoApadrinamiento> getEstadoApadrinamientoById(Long id) {
        return estadoApadrinamientoRepository.findById(id);
    }

    public void deleteEstadoApadrinamiento(Long id) {
        estadoApadrinamientoRepository.deleteById(id);
    }
}
