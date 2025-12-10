package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Categoria;
import com.ucansave.api_ucansave.repository.CategoriaRepository;
import com.ucansave.api_ucansave.service.CategoriaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias") 
@CrossOrigin(origins = "http://localhost:5173")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @PostMapping("/save")
    public Categoria saveCategoria(@RequestBody Categoria cat) {
        return categoriaService.saveCategoria(cat);
    }

    @GetMapping("/all")
    public List<Categoria> getAllCategoria() {
        return categoriaService.getAllCategoria();
    }

    @GetMapping("/find/{id}")
    public Optional<Categoria> getCategoriaById(@PathVariable Long id) {
        return categoriaService.getCategoriaById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Categoria> putCategoriaById(@PathVariable Long id, @RequestBody Categoria entity) {
        return categoriaRepository.findById(id)
        .map(categoriaExiste -> {
            categoriaExiste.setNombreCategoria(entity.getNombreCategoria());

            Categoria categoriaUpdate = categoriaRepository.save(categoriaExiste);
            return ResponseEntity.ok(categoriaUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCategoria(@PathVariable Long id) {
        categoriaService.deleteCategoria(id);
    }
}