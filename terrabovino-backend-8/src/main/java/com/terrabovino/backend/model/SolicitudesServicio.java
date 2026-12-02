package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes_servicio")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudesServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "servicio_id")
    private Long servicioId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "prioridad")
    private String prioridad;
    @Column(name = "fecha_solicitada")
    private LocalDate fechaSolicitada;
    @Column(name = "franja_horaria")
    private String franjaHoraria;
    @Column(name = "profesional_asignado_id")
    private Long profesionalAsignadoId;
    @Column(name = "estado_solicitud")
    private String estadoSolicitud;
    @Column(name = "notas")
    private String notas;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
