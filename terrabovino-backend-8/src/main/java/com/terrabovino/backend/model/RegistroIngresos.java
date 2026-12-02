package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_ingresos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroIngresos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "concepto")
    private String concepto;
    @Column(name = "categoria")
    private String categoria;
    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "metodo_pago")
    private String metodoPago;
    @Column(name = "referencia_comprobante")
    private String referenciaComprobante;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
