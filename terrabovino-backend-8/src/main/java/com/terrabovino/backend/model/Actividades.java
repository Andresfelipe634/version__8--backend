package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "actividades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Actividades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "codigo_identificador")
    private String codigoIdentificador;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "categoria")
    private String categoria;
    @Column(name = "prioridad")
    private String prioridad;
    @Column(name = "fecha_programada")
    private LocalDate fechaProgramada;
    @Column(name = "hora_inicio")
    private LocalTime horaInicio;
    @Column(name = "hora_fin")
    private LocalTime horaFin;
    @Column(name = "ubicacion")
    private String ubicacion;
    @Column(name = "potrero_id")
    private Long potreroId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "estado")
    private String estado;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_completada")
    private LocalDateTime fechaCompletada;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
