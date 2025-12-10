package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Usuario;
import com.ucansave.api_ucansave.repository.UsuarioRepository;
import com.ucansave.api_ucansave.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/save")
    public Usuario saveUsuario(@RequestBody Usuario user) {
        return usuarioService.saveUsuario(user);
    }

    @GetMapping("/all")
    public List<Usuario> getAllUsuario() {
        return usuarioService.getAllUsuario();
    }

    @GetMapping("/find/{id}")
    public Optional<Usuario> getUsuarioById(@PathVariable Long id) {
        return usuarioService.getUsuarioById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Usuario> putUsuarioById(@PathVariable Long id, @RequestBody Usuario entity) {
        return usuarioRepository.findById(id)
        .map(usuarioExiste -> {
            usuarioExiste.setNombre(entity.getNombre());
            usuarioExiste.setApellido(entity.getApellido());
            usuarioExiste.setEmail(entity.getEmail());
            usuarioExiste.setPasswordHash(entity.getPasswordHash());
            usuarioExiste.setFechaRegistro(entity.getFechaRegistro());

            Usuario usuarioUpdate = usuarioRepository.save(usuarioExiste);
            return ResponseEntity.ok(usuarioUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUsuarioById(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }
}