package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto;

import lombok.*;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Getter
@Setter
public class ParameterDto {
    private String priNombre;
    private String priValor;
}
