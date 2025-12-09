package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request;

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
