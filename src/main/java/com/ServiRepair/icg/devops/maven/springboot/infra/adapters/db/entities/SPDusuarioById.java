package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name="DropUsuariosByiDMapping",
        classes= @ConstructorResult(
                targetClass = GenericDto.class,
                columns = {
                        @ColumnResult(name="RESULT",type= Long.class),
                        @ColumnResult(name="MSG",type= String.class)

                }
        )
)

@NamedStoredProcedureQuery(
        name = "DROP_USUARIOS_BYID",
        procedureName = "BAC.SERVICE_REPAIR.DROP_USUARIOS_BYID",
        resultSetMappings = "DropUsuariosByiDMapping",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USER_ID" ,type= Long.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)

@Entity
public class SPDusuarioById {
    @Id
    private Long id;
}
