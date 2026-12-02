package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "correo")
    private String correo;
    @Column(name = "documento_identidad")
    private String documentoIdentidad;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "rol_id")
    private Long rolId;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "estado")
    private String estado;
    @Column(name = "password_hash")
    private String passwordHash;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
