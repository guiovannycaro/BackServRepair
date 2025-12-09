package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDto {
    private String USU_CORREO;
    private String USU_PASSWORD;
}