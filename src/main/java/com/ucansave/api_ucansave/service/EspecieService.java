package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Especie;
import com.ucansave.api_ucansave.repository.EspecieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EspecieService {

    @Autowired
    private EspecieRepository especieRepository;

    public List<Especie> getAllEspecie() {
        return especieRepository.findAll();
    }

    public Especie saveEspecie(Especie especie) {
        return especieRepository.save(especie);
    }

    public Optional<Especie> getEspecieById(Long id) {
        return especieRepository.findById(id);
    }

    public void deleteEspecie(Long id) {
        especieRepository.deleteById(id);
    }
}
