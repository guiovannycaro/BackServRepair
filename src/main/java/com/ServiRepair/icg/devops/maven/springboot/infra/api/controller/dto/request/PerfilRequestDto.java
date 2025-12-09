package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request;

import jakarta.persistence.ColumnResult;
import lombok.*;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilRequestDto {
    Long    rolID;
    String  rolDESCRIPCION;
    Long    rolESTADO;
}
