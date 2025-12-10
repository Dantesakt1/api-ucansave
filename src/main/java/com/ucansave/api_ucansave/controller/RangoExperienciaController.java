package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.RangoExperiencia;
import com.ucansave.api_ucansave.repository.RangoExperienciaRepository;
import com.ucansave.api_ucansave.service.RangoExperienciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rangos-experiencia")
@CrossOrigin(origins = "http://localhost:5173")
public class RangoExperienciaController {

    @Autowired
    private RangoExperienciaService rangoExperienciaService;
    @Autowired
    private RangoExperienciaRepository rangoExperienciaRepository;

    @PostMapping("/save")
    public RangoExperiencia saveRangoExperiencia(@RequestBody RangoExperiencia rango) {
        return rangoExperienciaService.saveRangoExperiencia(rango);
    }

    @GetMapping("/all")
    public List<RangoExperiencia> getAllRangoExperiencia() {
        return rangoExperienciaService.getAllRangoExperiencia();
    }

    @GetMapping("/find/{id}")
    public Optional<RangoExperiencia> getRangoExperienciaById(@PathVariable Long id) {
        return rangoExperienciaService.getRangoExperienciaById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteRangoExperiencia(@PathVariable Long id){
        rangoExperienciaService.deleteRangoExperiencia(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<RangoExperiencia> putRangoExperiencia(@PathVariable Long id, @RequestBody RangoExperiencia entity) {
        return rangoExperienciaRepository.findById(id)
        .map(rangoExiste -> {
            rangoExiste.setDescripcionRango(entity.getDescripcionRango());

            RangoExperiencia rangoUpdate = rangoExperienciaRepository.save(rangoExiste);
            return ResponseEntity.ok(rangoUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}