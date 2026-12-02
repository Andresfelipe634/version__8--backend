package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_razon_social")
    private String nombreRazonSocial;
    @Column(name = "nit_cedula")
    private String nitCedula;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "municipio")
    private String municipio;
    @Column(name = "tipo_cliente")
    private String tipoCliente;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
