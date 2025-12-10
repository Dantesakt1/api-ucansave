package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Animal;
import com.ucansave.api_ucansave.repository.AnimalRepository;
import com.ucansave.api_ucansave.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/animales")
@CrossOrigin(origins = "http://localhost:5173")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private AnimalRepository animalRepository;

    @PostMapping("/save")
    public Animal saveAnimal(@RequestBody Animal animal) {
        return animalService.saveAnimal(animal);
    }

    @GetMapping("/all")
    public List<Animal> getAllAnimal() {
        return animalService.getAllAnimal();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAnimal(@PathVariable Long id){
        animalService.deleteAnimal(id);
    }

    @GetMapping("/find/{id}")
    public Optional<Animal> getAnimalId(@PathVariable Long id) {
        return animalService.getAnimalById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Animal> putAnimalById(@PathVariable Long id, @RequestBody Animal entity) {
        
        return animalRepository.findById(id)
        .map(animalExiste ->{
            animalExiste.setNombreAnimal(entity.getNombreAnimal());
            animalExiste.setHistoriaRescate(entity.getHistoriaRescate());
            animalExiste.setCostoApadrinamiento(entity.getCostoApadrinamiento());
            animalExiste.setUrlImagen(entity.getUrlImagen());
            animalExiste.setEspecie(entity.getEspecie());
            Animal animalUpdate = animalRepository.save(animalExiste);
            return ResponseEntity.ok(animalUpdate);
        }).orElseGet(()-> ResponseEntity.notFound().build());
    }


}
