package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class LoginDto {
    String usuCORREO;
    String usuPASSWORD;
}
