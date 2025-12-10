package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Comuna;
import com.ucansave.api_ucansave.repository.ComunaRepository;
import com.ucansave.api_ucansave.service.ComunaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comunas")
@CrossOrigin(origins = "http://localhost:5173")
public class ComunaController {

    @Autowired
    private ComunaService comunaService;

    @Autowired
    private ComunaRepository comunaRepository;

    @PostMapping("/save")
    public Comuna saveComuna(@RequestBody Comuna comuna) {
        return comunaService.saveComuna(comuna);
    }

    @GetMapping("/all")
    public List<Comuna> getAllComuna() {
        return comunaService.getAllComuna();
    }

    @GetMapping("/find/{id}")
    public Optional<Comuna> getComunaById(@PathVariable Long id) {
        return comunaService.getComunaById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteComuna(@PathVariable Long id) {
        comunaService.deleteComuna(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Comuna> putComunaById(@PathVariable Long id, @RequestBody Comuna entity) {
        return comunaRepository.findById(id)
        .map(comunaExiste -> {
            comunaExiste.setNombreComuna(entity.getNombreComuna());
            comunaExiste.setRegion(entity.getRegion());

            Comuna comunaUpdate = comunaRepository.save(comunaExiste);
            return ResponseEntity.ok(comunaUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
