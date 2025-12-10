package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Apadrinamiento;
import com.ucansave.api_ucansave.repository.ApadrinamientoRepository;
import com.ucansave.api_ucansave.service.ApadrinamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/apadrinamientos")
@CrossOrigin(origins = "http://localhost:5173")
public class ApadrinamientoController {

    @Autowired
    private ApadrinamientoService apadrinamientoService;

    @Autowired
    private ApadrinamientoRepository apadrinamientoRepository;

    @PostMapping("/save")
    public Apadrinamiento saveApadrinamiento(@RequestBody Apadrinamiento apadrinamiento) {
        return apadrinamientoService.saveApadrinamiento(apadrinamiento);
    }

    @GetMapping("/all")
    public List<Apadrinamiento> getAllApadrinamiento() {
        return apadrinamientoService.getAllApadrinamiento();
    }

    @GetMapping("/find/{id}")
    public Optional<Apadrinamiento> getApadrinamientoById(@PathVariable Long id) {
        return apadrinamientoService.getApadrinamientoById(id);
    }

    // --- (historial por usuario) ---
    @GetMapping("/historial/{id}")
    public List<Apadrinamiento> getHistorialPorUsuario(@PathVariable Long id) {
        return apadrinamientoService.getHistorialByUsuarioId(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Apadrinamiento> putApadrinamientoById(@PathVariable Long id, @RequestBody Apadrinamiento entity) {
        
        return apadrinamientoRepository.findById(id)
        .map(apadrinamientoExiste -> {
            apadrinamientoExiste.setMontoPagado(entity.getMontoPagado());
            apadrinamientoExiste.setIdTransaccionPago(entity.getIdTransaccionPago());
            
            // (foreign keys)
            apadrinamientoExiste.setUsuario(entity.getUsuario());
            apadrinamientoExiste.setAnimal(entity.getAnimal());
            apadrinamientoExiste.setMetodoPago(entity.getMetodoPago());
            apadrinamientoExiste.setDireccionFacturacion(entity.getDireccionFacturacion());
            apadrinamientoExiste.setEstadoApadrinamiento(entity.getEstadoApadrinamiento());

            Apadrinamiento apadrinamientoUpdate = apadrinamientoRepository.save(apadrinamientoExiste);
            return ResponseEntity.ok(apadrinamientoUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteApadrinamiento(@PathVariable Long id){
        apadrinamientoService.deleteApadrinamiento(id);
    }
}