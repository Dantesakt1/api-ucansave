package com.ucansave.api_ucansave.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ucansave.api_ucansave.model.Formulario;
import com.ucansave.api_ucansave.repository.FormularioRepository;

import java.util.List;
import java.util.Optional;
import java.time.OffsetDateTime;

@Service
public class FormularioService {

    @Autowired
    private FormularioRepository formularioRepository;

    public List<Formulario> getAllFormulario() {
        return formularioRepository.findAll();
    }

    public Formulario saveFormulario(Formulario formulario) {
        // Opcional: Si no viene fecha, poner la actual
        if (formulario.getFechaPostulacion() == null) {
            formulario.setFechaPostulacion(OffsetDateTime.now());
        }
        return formularioRepository.save(formulario);
    }

    public Optional<Formulario> getFormularioById(Long id) {
        return formularioRepository.findById(id);
    }

    public void deleteFormulario(Long id) {
        formularioRepository.deleteById(id);
    }
}