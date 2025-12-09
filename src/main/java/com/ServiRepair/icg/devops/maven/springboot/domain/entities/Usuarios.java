package com.ServiRepair.icg.devops.maven.springboot.domain.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Usuarios {
    Integer usuID;
    String usuNOMBRES;
    String usuDIRECCION;
    String usuTELEFONO;
    String usuTELEFONO_DOS;
    String usuCORREO;
    String usuNUMERO_DOCUMENTO;
    String usuPASSWORD;
    Integer usuTIPO_DOCUMENTO;
    Integer usuROL_ID;
    Integer usuCIUDAD_ID;
}
