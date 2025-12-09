package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponseDto {
    private String status;
    private String message;
}
