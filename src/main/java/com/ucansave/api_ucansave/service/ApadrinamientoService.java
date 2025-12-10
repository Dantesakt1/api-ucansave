package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Apadrinamiento;
import com.ucansave.api_ucansave.repository.ApadrinamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ApadrinamientoService {

    @Autowired
    private ApadrinamientoRepository apadrinamientoRepository;

    public List<Apadrinamiento> getAllApadrinamiento() {
        return apadrinamientoRepository.findAll();
    }

    public Apadrinamiento saveApadrinamiento(Apadrinamiento apadrinamiento) {
        apadrinamiento.setFechaApadrinamiento(OffsetDateTime.now());
        
        return apadrinamientoRepository.save(apadrinamiento);
    }

    public Optional<Apadrinamiento> getApadrinamientoById(Long id) {
        return apadrinamientoRepository.findById(id);
    }

    public void deleteApadrinamiento(Long id) {
        apadrinamientoRepository.deleteById(id);
    }

    public List<Apadrinamiento> getHistorialByUsuarioId(Long idUsuario) {
        return apadrinamientoRepository.findByUsuarioIdUsuarioOrderByFechaApadrinamientoDesc(idUsuario);
    }
}
