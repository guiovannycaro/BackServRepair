package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApisResponse<T> {
    private int codeError;
    private String message;
    private T data;
}
