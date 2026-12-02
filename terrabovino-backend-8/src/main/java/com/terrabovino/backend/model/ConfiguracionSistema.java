package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "configuracion_sistema")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracionSistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "nombre_sistema")
    private String nombreSistema;
    @Column(name = "zona_horaria")
    private String zonaHoraria;
    @Column(name = "moneda")
    private String moneda;
    @Column(name = "unidad_peso")
    private String unidadPeso;
    @Column(name = "unidad_leche")
    private String unidadLeche;
    @Column(name = "unidad_area")
    private String unidadArea;
    @Column(name = "dias_descanso_potrero")
    private Integer diasDescansoPotrero;
    @Column(name = "dias_gestacion_esperada")
    private Integer diasGestacionEsperada;
    @Column(name = "dias_alerta_vencimiento")
    private Integer diasAlertaVencimiento;
    @Column(name = "minutos_inactividad_sesion")
    private Integer minutosInactividadSesion;
    @Column(name = "alerta_retiro_medicamento")
    private Boolean alertaRetiroMedicamento;
    @Column(name = "copias_seguridad_auto")
    private Boolean copiasSeguridadAuto;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
