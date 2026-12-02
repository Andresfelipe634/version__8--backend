package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "otros_productos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtrosProductos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "producto_nombre")
    private String productoNombre;
    @Column(name = "fecha_recoleccion")
    private LocalDate fechaRecoleccion;
    @Column(name = "cantidad")
    private BigDecimal cantidad;
    @Column(name = "unidad_medida")
    private String unidadMedida;
    @Column(name = "destino_uso")
    private String destinoUso;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
