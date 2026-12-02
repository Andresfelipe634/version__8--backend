package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compras_insumos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComprasInsumos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "proveedor_id")
    private Long proveedorId;
    @Column(name = "insumo_id")
    private Long insumoId;
    @Column(name = "fecha_compra")
    private LocalDate fechaCompra;
    @Column(name = "cantidad")
    private BigDecimal cantidad;
    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;
    @Column(name = "costo_total")
    private BigDecimal costoTotal;
    @Column(name = "numero_factura")
    private String numeroFactura;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
