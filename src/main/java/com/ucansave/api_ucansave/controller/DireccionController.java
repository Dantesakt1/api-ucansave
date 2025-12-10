package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Direccion;
import com.ucansave.api_ucansave.repository.DireccionRepository;
import com.ucansave.api_ucansave.service.DireccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/direcciones")
@CrossOrigin(origins = "http://localhost:5173")
public class DireccionController {

    @Autowired
    private DireccionService direccionService;

    @Autowired
    private DireccionRepository direccionRepository;

    @PostMapping("/save")
    public Direccion saveDireccion(@RequestBody Direccion direccion) {
        return direccionService.saveDireccion(direccion);
    }

    @GetMapping("/all")
    public List<Direccion> getAllDireccion() {
        return direccionService.getAllDireccion();
    }

    @GetMapping("/find/{id}")
    public Optional<Direccion> getDireccionById(@PathVariable Long id) {
        return direccionService.getDireccionById(id);
    }

    @GetMapping("/por-usuario/{id}")
    public List<Direccion> getDireccionesPorUsuario(@PathVariable Long id) {
        return direccionService.getDireccionesByUsuarioId(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteDireccion(@PathVariable Long id){
        direccionService.deleteDireccion(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Direccion> putDireccionById(@PathVariable Long id, @RequestBody Direccion entity) {
        
        return direccionRepository.findById(id)
        .map(direccionExiste -> {

            direccionExiste.setCalleNumero(entity.getCalleNumero());
            direccionExiste.setDeptoCasa(entity.getDeptoCasa());
            direccionExiste.setEsDireccionFacturacion(entity.isEsDireccionFacturacion());
            // (foreign keys)
            direccionExiste.setComuna(entity.getComuna());
            direccionExiste.setUsuario(entity.getUsuario());
            
            Direccion direccionUpdate = direccionRepository.save(direccionExiste);
            return ResponseEntity.ok(direccionUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
