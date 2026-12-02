package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "consumo_agua")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsumoAgua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "potrero_id")
    private Long potreroId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "lectura_medidor_m3")
    private BigDecimal lecturaMedidorM3;
    @Column(name = "consumo_diario_litros")
    private BigDecimal consumoDiarioLitros;
    @Column(name = "calidad_agua")
    private String calidadAgua;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
