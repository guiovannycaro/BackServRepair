package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LogProccess {
    private String ApiName;
    private String pathlog;
    private String typelog;
    private String log;
    private String codeerror;
    private String DescriptionError;

}
