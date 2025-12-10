package com.ucansave.api_ucansave.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ucansave.api_ucansave.model.EstadoFormulario;
import com.ucansave.api_ucansave.repository.EstadoFormularioRepository;
import com.ucansave.api_ucansave.service.EstadoFormularioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estados-formulario")
@CrossOrigin(origins = "http://localhost:5173")
public class EstadoFormularioController {

    @Autowired
    private EstadoFormularioService estadoFormularioService;
    @Autowired
    private EstadoFormularioRepository efRepository;

    @PostMapping("/save")
    public EstadoFormulario saveEstadoFormulario(@RequestBody EstadoFormulario estado) {
        return estadoFormularioService.saveEstadoFormulario(estado);
    }

    @GetMapping("/all")
    public List<EstadoFormulario> getAllEstadoFormulario() {
        return estadoFormularioService.getAllEstadoFormulario();
    }

    @GetMapping("/find/{id}")
    public Optional<EstadoFormulario> getEstadoFormularioById(@PathVariable Long id) {
        return estadoFormularioService.getEstadoFormularioById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEstadoFormulario(@PathVariable Long id){
        estadoFormularioService.deleteEstadoFormulario(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EstadoFormulario> putEstadoFormularioById(@PathVariable Long id, @RequestBody EstadoFormulario entity) {

        return efRepository.findById(id)
        .map(efExiste ->{
            efExiste.setNombreEstado(entity.getNombreEstado());

            EstadoFormulario efUpdate = efRepository.save(efExiste);
            return ResponseEntity.ok(efUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}