package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bovinos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bovinos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "potrero_id")
    private Long potreroId;
    @Column(name = "numero_arete")
    private String numeroArete;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "sexo")
    private String sexo;
    @Column(name = "raza")
    private String raza;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "peso_nacimiento_kg")
    private BigDecimal pesoNacimientoKg;
    @Column(name = "padre_id")
    private Long padreId;
    @Column(name = "madre_id")
    private Long madreId;
    @Column(name = "proposito")
    private String proposito;
    @Column(name = "estado_salud")
    private String estadoSalud;
    @Column(name = "estado_productivo")
    private String estadoProductivo;
    @Column(name = "foto_url")
    private String fotoUrl;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
