package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "proveedores")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Proveedores {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre_empresa")
    private String nombreEmpresa;
    @Column(name = "nit_cedula")
    private String nitCedula;
    @Column(name = "contacto_principal")
    private String contactoPrincipal;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "tipo_insumos_servicios")
    private String tipoInsumosServicios;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
