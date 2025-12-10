package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name="apadrinamiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Apadrinamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_apadrinamiento")
    private Long idApadrinamiento;

    @Column(name="monto_pagado", nullable = false)
    private BigDecimal montoPagado;

    @Column(name="fecha_apadrinamiento")
    private OffsetDateTime fechaApadrinamiento;

    @Column(name="id_transaccion_pago")
    private String idTransaccionPago; // El 'tr_xxxx' del gateway de pago

    // --- relación con usuario ---
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // --- relación con animal ---
    @ManyToOne
    @JoinColumn(name = "id_animal", nullable = false)
    private Animal animal;

    // --- relación con metodoPago ---
    @ManyToOne
    @JoinColumn(name = "id_metodo_pago", nullable = false)
    private MetodoPago metodoPago;

    // --- relación con direccion ---
    @ManyToOne
    @JoinColumn(name = "id_direccion_facturacion", nullable = false)
    private Direccion direccionFacturacion;

    // --- relación con estadoapadrinamiento ---
    @ManyToOne
    @JoinColumn(name = "id_estado_apadrinamiento", nullable = false)
    private EstadoApadrinamiento estadoApadrinamiento;

}
