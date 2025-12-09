package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request;


import lombok.*;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilDto {
    String usuNOMBRES;
    String usuCORREO;
    Long perfilID;
    String perfilDESCRIPCION;
}
