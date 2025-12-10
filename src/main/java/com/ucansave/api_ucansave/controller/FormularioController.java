package com.ucansave.api_ucansave.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ucansave.api_ucansave.model.Formulario;
import com.ucansave.api_ucansave.repository.FormularioRepository;
import com.ucansave.api_ucansave.service.FormularioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/formularios")
@CrossOrigin(origins = "http://localhost:5173")
public class FormularioController {

    @Autowired
    private FormularioService formularioService;

    @Autowired
    private FormularioRepository formularioRepository;

    @PostMapping("/save")
    public Formulario saveFormulario(@RequestBody Formulario formulario) {
        return formularioService.saveFormulario(formulario);
    }

    @GetMapping("/all")
    public List<Formulario> getAllFormulario() {
        return formularioService.getAllFormulario();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFormulario(@PathVariable Long id){
        formularioService.deleteFormulario(id);
    }

    @GetMapping("/find/{id}")
    public Optional<Formulario> getFormularioId(@PathVariable Long id) {
        return formularioService.getFormularioById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Formulario> putFormularioById(@PathVariable Long id, @RequestBody Formulario entity) {
        
        return formularioRepository.findById(id)
        .map(formularioExiste ->{
            formularioExiste.setNombreCompleto(entity.getNombreCompleto());
            formularioExiste.setCorreoElectronico(entity.getCorreoElectronico());
            formularioExiste.setMotivacion(entity.getMotivacion());
            formularioExiste.setUrlCv(entity.getUrlCv());
            formularioExiste.setRangoExperiencia(entity.getRangoExperiencia());
            formularioExiste.setEstadoFormulario(entity.getEstadoFormulario());
            
            Formulario formularioUpdate = formularioRepository.save(formularioExiste);
            return ResponseEntity.ok(formularioUpdate);
        }).orElseGet(()-> ResponseEntity.notFound().build());
    }
}