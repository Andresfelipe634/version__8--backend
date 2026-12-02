package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteResponseDTO {
    private Long id;
    private Long fincaId;
    private String nombre;
    private String descripcion;
    private String proposito;
}
