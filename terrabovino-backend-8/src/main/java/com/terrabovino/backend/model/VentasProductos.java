package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas_productos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentasProductos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "cliente_id")
    private Long clienteId;
    @Column(name = "producto")
    private String producto;
    @Column(name = "fecha_venta")
    private LocalDate fechaVenta;
    @Column(name = "cantidad")
    private BigDecimal cantidad;
    @Column(name = "unidad_medida")
    private String unidadMedida;
    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;
    @Column(name = "total_facturado")
    private BigDecimal totalFacturado;
    @Column(name = "estado_pago")
    private String estadoPago;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
