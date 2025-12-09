package com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.dto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RsCyberArkDto {
    private String responseCode;
    private String responseDescription;
    private String secret;
}
