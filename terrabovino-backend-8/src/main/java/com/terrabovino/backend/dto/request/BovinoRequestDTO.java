package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class BovinoRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    private Long loteId;
    private Long potreroId;

    @NotBlank(message = "El numero de arete es obligatorio")
    private String numeroArete;

    private String nombre;

    @NotBlank(message = "El sexo es obligatorio")
    private String sexo;

    @NotBlank(message = "La raza es obligatoria")
    private String raza;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    private BigDecimal pesoNacimientoKg;
    private String proposito;
    private String estadoSalud;
    private String estadoProductivo;
    private String fotoUrl;
    private String observaciones;
}
