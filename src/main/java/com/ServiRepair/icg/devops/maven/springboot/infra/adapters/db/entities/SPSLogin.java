package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.LoginDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name = "UserMapping",
        classes = @ConstructorResult(
                targetClass = LoginRequestDto.class,
                columns = {
                        @ColumnResult(name = "USU_CORREO", type = String.class),
                        @ColumnResult(name = "USU_PASSWORD", type = String.class)
                }
        )
)

@NamedStoredProcedureQuery(
        name = "VALIDAR_USUARIOS",
        procedureName = "BAC.SERVICE_REPAIR.VALIDAR_USUARIOS",
        resultSetMappings = "UserMapping",
        parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_USER_CORREO", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_USER_PASSWORD", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "C_DATASET", type = void.class)
        }
)
@Entity
public class SPSLogin {
    @Id
    private Long id;
}
