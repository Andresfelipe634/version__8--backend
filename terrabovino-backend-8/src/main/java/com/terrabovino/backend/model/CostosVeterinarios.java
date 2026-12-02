package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "costos_veterinarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CostosVeterinarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "concepto_servicio")
    private String conceptoServicio;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "fecha_servicio")
    private LocalDate fechaServicio;
    @Column(name = "costo_total")
    private BigDecimal costoTotal;
    @Column(name = "factura_numero")
    private String facturaNumero;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
