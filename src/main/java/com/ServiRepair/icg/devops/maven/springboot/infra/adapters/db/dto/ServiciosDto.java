package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ServiciosDto {
    Long servID;
    String servTITULO;
    String servDESCRIPCION;
    String servOBSERVACIONES;
    String servIMAGEN;
}
