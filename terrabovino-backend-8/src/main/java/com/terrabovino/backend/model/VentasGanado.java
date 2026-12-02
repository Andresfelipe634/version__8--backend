package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentasGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "cliente_id")
    private Long clienteId;
    @Column(name = "fecha_salida")
    private LocalDate fechaSalida;
    @Column(name = "cantidad_cabezas")
    private Integer cantidadCabezas;
    @Column(name = "peso_bascula_kg")
    private BigDecimal pesoBasculaKg;
    @Column(name = "precio_pactado_kg")
    private BigDecimal precioPactadoKg;
    @Column(name = "valor_total_liquidado")
    private BigDecimal valorTotalLiquidado;
    @Column(name = "guia_sanitaria_ica")
    private String guiaSanitariaIca;
    @Column(name = "estado_pago")
    private String estadoPago;
    @Column(name = "vendedor_id")
    private Long vendedorId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
