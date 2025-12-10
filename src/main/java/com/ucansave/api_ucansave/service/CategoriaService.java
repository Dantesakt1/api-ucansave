package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Categoria;
import com.ucansave.api_ucansave.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> getAllCategoria() {
        return categoriaRepository.findAll();
    }

    public Categoria saveCategoria(Categoria cat) {
        return categoriaRepository.save(cat);
    }

    public Optional<Categoria> getCategoriaById(Long id) {
        return categoriaRepository.findById(id);
    }

    public void deleteCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }
}