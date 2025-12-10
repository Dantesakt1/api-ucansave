package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.RangoExperiencia;
import com.ucansave.api_ucansave.repository.RangoExperienciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RangoExperienciaService {

    @Autowired
    private RangoExperienciaRepository rangoExperienciaRepository;

    public List<RangoExperiencia> getAllRangoExperiencia() {
        return rangoExperienciaRepository.findAll();
    }

    public RangoExperiencia saveRangoExperiencia(RangoExperiencia rango) {
        return rangoExperienciaRepository.save(rango);
    }

    public Optional<RangoExperiencia> getRangoExperienciaById(Long id) {
        return rangoExperienciaRepository.findById(id);
    }

    public void deleteRangoExperiencia(Long id) {
        rangoExperienciaRepository.deleteById(id);
    }
}