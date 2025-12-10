package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Especie;
import com.ucansave.api_ucansave.repository.EspecieRepository;
import com.ucansave.api_ucansave.service.EspecieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/especies")
@CrossOrigin(origins = "http://localhost:5173")
public class EspecieController {

    @Autowired
    private EspecieService especieService;

    @Autowired
    private EspecieRepository especieRepository;

    @PostMapping("/save")
    public Especie saveEspecie(@RequestBody Especie especie) {
        return especieService.saveEspecie(especie);
    }

    @GetMapping("/all")
    public List<Especie> getAllEspecie() {
        return especieService.getAllEspecie();
    }

    @GetMapping("/find/{id}")
    public Optional<Especie> getEspecieById(@PathVariable Long id) {
        return especieService.getEspecieById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEspecie(@PathVariable Long id) {
        especieService.deleteEspecie(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Especie> putEspecieById(@PathVariable Long id, @RequestBody Especie entity) {
        return especieRepository.findById(id)
        .map(especieExiste -> {
            especieExiste.setNombreComun(entity.getNombreComun());
            especieExiste.setNombreCientifico(entity.getNombreCientifico());
            especieExiste.setAmenazasPrincipales(entity.getAmenazasPrincipales());
            especieExiste.setCategoria(entity.getCategoria());
            especieExiste.setEstadoConservacion(entity.getEstadoConservacion());
            Especie especieUpdate = especieRepository.save(especieExiste);
            return ResponseEntity.ok(especieUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
