package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "inseminaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inseminaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "hembra_id")
    private Long hembraId;
    @Column(name = "codigo_pajilla_toro")
    private String codigoPajillaToro;
    @Column(name = "raza_toro")
    private String razaToro;
    @Column(name = "fecha_inseminacion")
    private LocalDate fechaInseminacion;
    @Column(name = "tecnico_inseminador_id")
    private Long tecnicoInseminadorId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
