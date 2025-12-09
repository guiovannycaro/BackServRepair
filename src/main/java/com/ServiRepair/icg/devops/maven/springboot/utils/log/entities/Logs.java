package com.ServiRepair.icg.devops.maven.springboot.utils.log.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Logs {
    @JsonProperty("PathLog")
    private String pathLog;
    @JsonProperty("apiName")
    private String apiName;
    @JsonProperty("typeLog")
    private String typeLog;
    @JsonProperty("Log")
    private String log;

}
