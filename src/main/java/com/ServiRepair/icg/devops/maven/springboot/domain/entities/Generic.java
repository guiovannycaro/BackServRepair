package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Generic {
    private Long result;
    private String msg;
}
