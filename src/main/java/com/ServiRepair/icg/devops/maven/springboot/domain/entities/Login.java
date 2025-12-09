package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Login {
    String email;
    String password;
}
