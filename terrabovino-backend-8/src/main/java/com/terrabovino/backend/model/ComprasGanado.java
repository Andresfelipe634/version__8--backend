package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compras_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComprasGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "proveedor_id")
    private Long proveedorId;
    @Column(name = "fecha_compra")
    private LocalDate fechaCompra;
    @Column(name = "cantidad_cabezas")
    private Integer cantidadCabezas;
    @Column(name = "peso_total_kg")
    private BigDecimal pesoTotalKg;
    @Column(name = "precio_por_kg")
    private BigDecimal precioPorKg;
    @Column(name = "valor_total")
    private BigDecimal valorTotal;
    @Column(name = "guia_sanitaria_ica")
    private String guiaSanitariaIca;
    @Column(name = "comprador_id")
    private Long compradorId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
