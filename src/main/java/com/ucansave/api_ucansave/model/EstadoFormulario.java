package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="estado_formulario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoFormulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_estado_formulario")
    private Long idEstadoFormulario;

    @Column(name="nombre_estado", unique = true, nullable = false)
    private String nombreEstado;
}