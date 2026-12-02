package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles_permisos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RolesPermisos {

    @Column(name = "rol_id")
    private Long rolId;
    @Column(name = "permiso_id")
    private Long permisoId;
    @Column(name = "consultar")
    private Boolean consultar;
    @Column(name = "registrar")
    private Boolean registrar;
    @Column(name = "editar")
    private Boolean editar;
    @Column(name = "aprobar_exportar")
    private Boolean aprobarExportar;
}
