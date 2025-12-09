package com.ServiRepair.icg.devops.maven.springboot.utils.log.esception;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

public class LogsExeption extends ServiRepairException {
    public LogsExeption(int code,String message){
        super(code,message,null);
    }
}
