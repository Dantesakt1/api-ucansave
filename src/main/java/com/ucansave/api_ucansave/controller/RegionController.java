package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.model.Region;
import com.ucansave.api_ucansave.repository.RegionRepository;
import com.ucansave.api_ucansave.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/regiones")
@CrossOrigin(origins = "http://localhost:5173")
public class RegionController {

    @Autowired
    private RegionService regionService;
    @Autowired
    private RegionRepository regionRepository;

    @PostMapping("/save")
    public Region saveRegion(@RequestBody Region region) {
        return regionService.saveRegion(region);
    }

    @GetMapping("/all")
    public List<Region> getAllRegion() {
        return regionService.getAllRegion();
    }

    @GetMapping("/find/{id}")
    public Optional<Region> getRegionById(@PathVariable Long id) {
        return regionService.getRegionById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteRegion(@PathVariable Long id){
        regionService.deleteRegion(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Region> putRegionById(@PathVariable Long id, @RequestBody Region entity) {

        return regionRepository.findById(id)
        .map(regionExiste -> {
            regionExiste.setNombreRegion(entity.getNombreRegion());
            Region regionUpdate = regionRepository.save(regionExiste);
            return ResponseEntity.ok(regionUpdate);
        })
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
