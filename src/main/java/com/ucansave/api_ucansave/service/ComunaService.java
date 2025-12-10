package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Comuna;
import com.ucansave.api_ucansave.repository.ComunaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ComunaService {

    @Autowired
    private ComunaRepository comunaRepository;

    public List<Comuna> getAllComuna() {
        return comunaRepository.findAll();
    }

    // save() funciona para crear y actualizar
    public Comuna saveComuna(Comuna comuna) {
        return comunaRepository.save(comuna);
    }

    public Optional<Comuna> getComunaById(Long id) {
        return comunaRepository.findById(id);
    }

    public void deleteComuna(Long id) {
        comunaRepository.deleteById(id);
    }
}
