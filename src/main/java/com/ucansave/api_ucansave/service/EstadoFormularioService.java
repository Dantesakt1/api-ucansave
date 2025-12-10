package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.EstadoFormulario;
import com.ucansave.api_ucansave.repository.EstadoFormularioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EstadoFormularioService {

    @Autowired
    private EstadoFormularioRepository estadoFormularioRepository;

    public List<EstadoFormulario> getAllEstadoFormulario() {
        return estadoFormularioRepository.findAll();
    }

    public EstadoFormulario saveEstadoFormulario(EstadoFormulario estado) {
        return estadoFormularioRepository.save(estado);
    }

    public Optional<EstadoFormulario> getEstadoFormularioById(Long id) {
        return estadoFormularioRepository.findById(id);
    }

    public void deleteEstadoFormulario(Long id) {
        estadoFormularioRepository.deleteById(id);
    }
}