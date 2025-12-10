package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.EstadoApadrinamiento;
import com.ucansave.api_ucansave.repository.EstadoApadrinamientoRepository;
import com.ucansave.api_ucansave.service.EstadoApadrinamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estados-apadrinamiento")
@CrossOrigin(origins = "http://localhost:5173")
public class EstadoApadrinamientoController {

    @Autowired
    private EstadoApadrinamientoService estadoApadrinamientoService;

    @Autowired
    private EstadoApadrinamientoRepository estadoApadrinamientoRepository;

    @PostMapping("/save")
    public EstadoApadrinamiento saveEstadoApadrinamiento(@RequestBody EstadoApadrinamiento ea) {
        return estadoApadrinamientoService.saveEstadoApadrinamiento(ea);
    }

    @GetMapping("/all")
    public List<EstadoApadrinamiento> getAllEstadoApadrinamiento() {
        return estadoApadrinamientoService.getAllEstadoApadrinamiento();
    }

    @GetMapping("/find/{id}")
    public Optional<EstadoApadrinamiento> getEstadoApadrinamientoById(@PathVariable Long id) {
        return estadoApadrinamientoService.getEstadoApadrinamientoById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEstadoApadrinamiento(@PathVariable Long id) {
        estadoApadrinamientoService.deleteEstadoApadrinamiento(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EstadoApadrinamiento> updateEstadoApadrinamiento(@PathVariable Long id, @RequestBody EstadoApadrinamiento entity) {
        return estadoApadrinamientoRepository.findById(id)
        .map(eaExiste->{
            eaExiste.setNombreEstado(entity.getNombreEstado());
            EstadoApadrinamiento eaUpdate = estadoApadrinamientoRepository.save(eaExiste);
            return ResponseEntity.ok(eaUpdate);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
