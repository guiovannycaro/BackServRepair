package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CategoriaServicios {
    Long    cservId;
    String  cservDescripcion;
    Long    cservEstadoId;
}
