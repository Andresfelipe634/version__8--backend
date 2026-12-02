package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_alimentacion")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroAlimentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "potrero_id")
    private Long potreroId;
    @Column(name = "insumo_id")
    private Long insumoId;
    @Column(name = "fecha_suministro")
    private LocalDate fechaSuministro;
    @Column(name = "cantidad_suministrada")
    private BigDecimal cantidadSuministrada;
    @Column(name = "unidad_medida")
    private String unidadMedida;
    @Column(name = "costo_total")
    private BigDecimal costoTotal;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
