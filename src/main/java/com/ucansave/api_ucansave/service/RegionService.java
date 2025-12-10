package com.ucansave.api_ucansave.service;

import com.ucansave.api_ucansave.model.Region;
import com.ucansave.api_ucansave.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    @Autowired
    private RegionRepository regionRepository;

    public List<Region> getAllRegion() {
        return regionRepository.findAll();
    }

    public Region saveRegion(Region region) {
        return regionRepository.save(region);
    }

    public Optional<Region> getRegionById(Long id) {
        return regionRepository.findById(id);
    }

    public void deleteRegion(Long id) {
        regionRepository.deleteById(id);
    }
}
