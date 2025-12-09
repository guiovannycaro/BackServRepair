package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name = "PerfilMapping",
        classes = @ConstructorResult(
                targetClass = PerfilRequestDto.class,
                columns = {
                        @ColumnResult(name = "ROL_ID", type = Long.class),
                        @ColumnResult(name = "ROL_DESCRIPCION", type = String.class),
                        @ColumnResult(name = "ROL_ESTADO", type = Long.class)
                }
        )
)

@NamedStoredProcedureQuery(
        name = "OBTENER_PERFIL",
        procedureName = "BAC.SERVICE_REPAIR.OBTENER_PERFIL",
        resultSetMappings = "PerfilMapping",
        parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_USER_CORREO", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "C_DATASET", type = void.class)
        }
)


@Entity
public class SPSObtenerPerfil {
    @Id
    private Long id;
}
