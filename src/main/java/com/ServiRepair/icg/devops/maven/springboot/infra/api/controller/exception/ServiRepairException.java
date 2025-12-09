package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception;

import lombok.Getter;

@Getter
public class ServiRepairException extends Exception{
private final int statusCode;
public ServiRepairException(int statusCode,String message,Throwable cause){
    super(message,cause);
    this.statusCode = statusCode;
    }
}
