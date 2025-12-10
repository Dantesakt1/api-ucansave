package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="rango_experiencia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RangoExperiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_rango_experiencia")
    private Long idRangoExperiencia;

    @Column(name="descripcion_rango", unique = true, nullable = false)
    private String descripcionRango;
}