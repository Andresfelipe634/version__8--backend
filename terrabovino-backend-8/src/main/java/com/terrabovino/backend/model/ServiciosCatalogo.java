package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "servicios_catalogo")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiciosCatalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_servicio")
    private String nombreServicio;
    @Column(name = "categoria_area")
    private String categoriaArea;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "tarifa_estimada")
    private BigDecimal tarifaEstimada;
    @Column(name = "disponibilidad")
    private Boolean disponibilidad;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
