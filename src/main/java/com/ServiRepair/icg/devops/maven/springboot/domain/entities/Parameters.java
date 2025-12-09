package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Parameters {
    private String priNombre;
    private String priValor;
}
