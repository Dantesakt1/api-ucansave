package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="especie")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Especie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_especie")
    private Long idEspecie;

    @Column(name="nombre_cientifico", unique = true, nullable = false)
    private String nombreCientifico;

    @Column(name="nombre_comun")
    private String nombreComun;

    @Column(name="amenazas_principales")
    private String amenazasPrincipales;

    // --- relación con categoria ---
    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;

    // --- relación con estadoconservacion ---
    @ManyToOne
    @JoinColumn(name = "id_estado", nullable = false)
    private EstadoConservacion estadoConservacion;

}