package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name = "PerfilUsuarioMapping",
        classes = @ConstructorResult(
                targetClass = PerfilDto.class,
                columns = {
                        @ColumnResult(name = "USU_NOMBRES", type = String.class),
                        @ColumnResult(name = "USU_CORREO", type = String.class),
                        @ColumnResult(name = "PERFIL_ID", type = Long.class),
                        @ColumnResult(name = "PERFIL_DESCRIPCION", type = String.class)
                }
        )
)

@NamedStoredProcedureQuery(
        name = "PERFIL_USUARIO",
        procedureName = "BAC.SERVICE_REPAIR.PERFIL_USUARIO",
        resultSetMappings = "PerfilUsuarioMapping",
        parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_USER_CORREO", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "C_DATASET", type = void.class)
        }
)



@Entity
public class SPSPerfilUsuario {
    @Id
    private Long id;
}
