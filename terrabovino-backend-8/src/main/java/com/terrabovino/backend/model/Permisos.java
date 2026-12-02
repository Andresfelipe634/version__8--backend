package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "permisos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Permisos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "modulo")
    private String modulo;
    @Column(name = "clave")
    private String clave;
    @Column(name = "accion")
    private String accion;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
