package com.ServiRepair.icg.devops.maven.springboot.utils.log.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class LogDto {

    private String status;
    private String message;
}
