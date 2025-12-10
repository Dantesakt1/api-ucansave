package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="direccion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_direccion")
    private Long idDireccion;

    @Column(name="calle_numero", nullable = false)
    private String calleNumero;

    @Column(name="depto_casa")
    private String deptoCasa;

    @Column(name="es_direccion_facturacion")
    private boolean esDireccionFacturacion;

    // --- relación con usuario ---
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // --- relación con comuna ---
    @ManyToOne
    @JoinColumn(name = "id_comuna", nullable = false)
    private Comuna comuna;

}
