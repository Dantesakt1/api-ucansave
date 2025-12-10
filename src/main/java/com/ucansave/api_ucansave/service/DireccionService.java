package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Direccion;
import com.ucansave.api_ucansave.repository.DireccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DireccionService {

    @Autowired
    private DireccionRepository direccionRepository;

    public List<Direccion> getAllDireccion() {
        return direccionRepository.findAll();
    }

    public Direccion saveDireccion(Direccion direccion) {
        return direccionRepository.save(direccion);
    }

    public Optional<Direccion> getDireccionById(Long id) {
        return direccionRepository.findById(id);
    }

    public void deleteDireccion(Long id) {
        direccionRepository.deleteById(id);
    }

    // Servicio para el método personalizado del repositorio
    public List<Direccion> getDireccionesByUsuarioId(Long idUsuario) {
        return direccionRepository.findByUsuarioIdUsuario(idUsuario);
    }
}
