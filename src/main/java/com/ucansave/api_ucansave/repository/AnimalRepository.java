package com.ucansave.api_ucansave.repository;

import com.ucansave.api_ucansave.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
}
