package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.MetodoPago;
import com.ucansave.api_ucansave.repository.MetodoPagoRepository;
import com.ucansave.api_ucansave.service.MetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/metodos-pago")
@CrossOrigin(origins = "http://localhost:5173")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;
    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    @PostMapping("/save")
    public MetodoPago saveMetodoPago(@RequestBody MetodoPago metodoPago) {
        return metodoPagoService.saveMetodoPago(metodoPago);
    }

    @GetMapping("/all")
    public List<MetodoPago> getAllMetodoPago() {
        return metodoPagoService.getAllMetodoPago();
    }

    @GetMapping("/por-usuario/{id}")
    public List<MetodoPago> getMetodosPagoPorUsuario(@PathVariable Long id) {
        return metodoPagoService.getMetodosPagoByUsuarioId(id);
    }

    @GetMapping("/find/{id}")
    public Optional<MetodoPago> getMetodoPagoById(@PathVariable Long id) {
        return metodoPagoService.getMetodoPagoById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MetodoPago> putMetodoPagoById(@PathVariable Long id, @RequestBody MetodoPago entity) {
        return metodoPagoRepository.findById(id)
        .map(metodoPagoExiste->{
            metodoPagoExiste.setTokenGateway(entity.getTokenGateway());
            metodoPagoExiste.setTipoTarjeta(entity.getTipoTarjeta());
            metodoPagoExiste.setUltimosCuatroDigitos(entity.getUltimosCuatroDigitos());
            metodoPagoExiste.setExpiracionMes(entity.getExpiracionMes());
            metodoPagoExiste.setExpiracionAno(entity.getExpiracionAno());
            metodoPagoExiste.setUsuario(entity.getUsuario());

            MetodoPago metodoPagoUpdate = metodoPagoRepository.save(metodoPagoExiste);
            return ResponseEntity.ok(metodoPagoUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMetodoPagoById(@PathVariable Long id) {
        metodoPagoRepository.deleteById(id);
    }
}
