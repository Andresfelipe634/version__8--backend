package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "rotaciones_potrero")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RotacionesPotrero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "potrero_id")
    private Long potreroId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "fecha_entrada")
    private LocalDate fechaEntrada;
    @Column(name = "fecha_salida_programada")
    private LocalDate fechaSalidaProgramada;
    @Column(name = "fecha_salida_real")
    private LocalDate fechaSalidaReal;
    @Column(name = "dias_ocupacion")
    private Integer diasOcupacion;
    @Column(name = "dias_descanso_requeridos")
    private Integer diasDescansoRequeridos;
    @Column(name = "estado_pasto_entrada")
    private String estadoPastoEntrada;
    @Column(name = "estado_pasto_salida")
    private String estadoPastoSalida;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
