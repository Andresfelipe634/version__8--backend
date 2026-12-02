package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "insumos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Insumos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "codigo_insumo")
    private String codigoInsumo;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "categoria")
    private String categoria;
    @Column(name = "unidad_medida")
    private String unidadMedida;
    @Column(name = "stock_actual")
    private BigDecimal stockActual;
    @Column(name = "stock_minimo")
    private BigDecimal stockMinimo;
    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;
    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;
    @Column(name = "lote_fabricante")
    private String loteFabricante;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
