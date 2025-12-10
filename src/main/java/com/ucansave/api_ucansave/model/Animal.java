package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name="animal")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_animal")
    private Long idAnimal;

    @Column(name="nombre_animal", nullable = false)
    private String nombreAnimal;

    @Column(name="historia_rescate")
    private String historiaRescate;

    @Column(name="costo_apadrinamiento", nullable = false)
    private BigDecimal costoApadrinamiento; // NUMERIC(10, 2) se mapea a BigDecimal

    @Column(name="url_imagen")
    private String urlImagen;

    // --- relación con especie ---
    @ManyToOne
    @JoinColumn(name = "id_especie", nullable = false)
    private Especie especie;
    
}