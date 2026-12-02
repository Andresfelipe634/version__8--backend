package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cuarentena")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cuarentena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;
    @Column(name = "fecha_salida_prevista")
    private LocalDate fechaSalidaPrevista;
    @Column(name = "fecha_salida_real")
    private LocalDate fechaSalidaReal;
    @Column(name = "motivo_cuarentena")
    private String motivoCuarentena;
    @Column(name = "estado_sanitario")
    private String estadoSanitario;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
