package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="metodo_pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_metodo_pago")
    private Long idMetodoPago;

    @Column(name="token_gateway", nullable = false)
    private String tokenGateway; // El token de Stripe, MercadoPago, etc.

    @Column(name="tipo_tarjeta")
    private String tipoTarjeta; // "Visa", "Mastercard"

    @Column(name="ultimos_cuatro_digitos", nullable = false)
    private String ultimosCuatroDigitos; // "4242"

    @Column(name="expiracion_mes", nullable = false)
    private Integer expiracionMes; // 12

    @Column(name="expiracion_ano", nullable = false)
    private Integer expiracionAno; // 2028

    // --- relación con usuario ---
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

}