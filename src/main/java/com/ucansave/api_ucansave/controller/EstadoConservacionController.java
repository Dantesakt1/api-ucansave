package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.EstadoConservacion;
import com.ucansave.api_ucansave.repository.EstadoConservacionRepository;
import com.ucansave.api_ucansave.service.EstadoConservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estados-conservacion")
@CrossOrigin(origins = "http://localhost:5173")
public class EstadoConservacionController {

    @Autowired
    private EstadoConservacionService estadoConservacionService;

    @Autowired
    private EstadoConservacionRepository ecRepository;

    @PostMapping("/save")
    public EstadoConservacion saveEstadoConservacion(@RequestBody EstadoConservacion ec) {
        return estadoConservacionService.saveEstadoConservacion(ec);
    }

    @GetMapping("/all")
    public List<EstadoConservacion> getAllEstadoConservacion() {
        return estadoConservacionService.getAllEstadoConservacion();
    }

    @GetMapping("/find/{id}")
    public Optional<EstadoConservacion> getEstadoConservacionById(@PathVariable Long id) {
        return estadoConservacionService.getEstadoConservacionById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEstadoConservacion(@PathVariable Long id){
        estadoConservacionService.deleteEstadoConservacion(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EstadoConservacion> updateEstadoConservacion(@PathVariable Long id, @RequestBody EstadoConservacion entity) {
        return ecRepository.findById(id)
        .map(ecExiste -> {
            ecExiste.setNombreEstado(entity.getNombreEstado());
            EstadoConservacion ecUpdate = estadoConservacionService.saveEstadoConservacion(ecExiste);
            return ResponseEntity.ok(ecUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}