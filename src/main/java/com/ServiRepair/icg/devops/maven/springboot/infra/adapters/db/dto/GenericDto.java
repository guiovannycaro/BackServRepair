package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class GenericDto {
    private Long result;
    private String msg;
}
