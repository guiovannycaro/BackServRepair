package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http.dto.request;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterLogsRequestDto {
    private String pathLog;
    private String apiName;
    private String log;
    private String typelog;
}
