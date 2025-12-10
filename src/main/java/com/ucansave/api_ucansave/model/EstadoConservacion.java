package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="estado_conservacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoConservacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_estado")
    private Long idEstado;

    @Column(name="nombre_estado", unique = true, nullable = false)
    private String nombreEstado;

}