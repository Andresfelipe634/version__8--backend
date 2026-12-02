package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "mantenimiento_equipos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MantenimientoEquipos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "equipo_id")
    private Long equipoId;
    @Column(name = "tipo_mantenimiento")
    private String tipoMantenimiento;
    @Column(name = "fecha_mantenimiento")
    private LocalDate fechaMantenimiento;
    @Column(name = "descripcion_trabajo")
    private String descripcionTrabajo;
    @Column(name = "costo_mantenimiento")
    private BigDecimal costoMantenimiento;
    @Column(name = "tecnico_responsable")
    private String tecnicoResponsable;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
