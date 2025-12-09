package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception;


import com.ServiRepair.icg.devops.maven.springboot.domain.entities.ApisResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApisResponse<Object>> handleTypeMismatch(MethodArgumentTypeMismatchException ex){
        if(ex.getRequiredType() != null && ex.getRequiredType().equals(LocalDate.class)){
            return ResponseEntity.badRequest().body(
                    new ApisResponse<>(HttpStatus.BAD_REQUEST.value(),
                            "formato de fecha invalido dd/mm/yyyy",null));
        }
        return ResponseEntity.badRequest().body(
                new ApisResponse<>(HttpStatus.BAD_REQUEST.value(),
                        "Parametro Invalido",null));

    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApisResponse<Object>> handleGenericException(Exception e){
        return ResponseEntity.badRequest().body(
                new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Error Interno",null));
    }


}
