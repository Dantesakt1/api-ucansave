package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="estado_apadrinamiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoApadrinamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_estado_apadrinamiento")
    private Long idEstadoApadrinamiento;

    @Column(name="nombre_estado", unique = true, nullable = false)
    private String nombreEstado;

}