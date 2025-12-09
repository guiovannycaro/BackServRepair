package com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.exception;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

public class CyberArkException extends ServiRepairException {
    public CyberArkException(int code, String message) {
        super(code,message,null);
    }
}
