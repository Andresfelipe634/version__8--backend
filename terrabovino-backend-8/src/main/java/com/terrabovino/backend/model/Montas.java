package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "montas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Montas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "hembra_id")
    private Long hembraId;
    @Column(name = "toro_id")
    private Long toroId;
    @Column(name = "fecha_monta")
    private LocalDate fechaMonta;
    @Column(name = "tipo_monta")
    private String tipoMonta;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
