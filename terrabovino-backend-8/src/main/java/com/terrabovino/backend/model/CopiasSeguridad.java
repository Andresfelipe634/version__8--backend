package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "copias_seguridad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CopiasSeguridad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "tamano_mb")
    private BigDecimal tamanoMb;
    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;
    @Column(name = "tipo_copia")
    private String tipoCopia;
    @Column(name = "estado")
    private String estado;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
