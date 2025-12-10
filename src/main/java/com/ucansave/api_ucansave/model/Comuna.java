package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="comuna")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_comuna")
    private Long idComuna;

    @Column(name="nombre_comuna", nullable = false)
    private String nombreComuna;

    // --- relación con region ---
    @ManyToOne
    @JoinColumn(name = "id_region", nullable = false)
    private Region region;
    
}