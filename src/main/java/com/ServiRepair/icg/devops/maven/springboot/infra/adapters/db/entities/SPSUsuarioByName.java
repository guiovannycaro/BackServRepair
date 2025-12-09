package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name="UsuariosByNameMapping",
        classes= @ConstructorResult(
                targetClass = UsersDto.class,
                columns = {
                        @ColumnResult(name="USU_ID",type= Integer.class),
                        @ColumnResult(name="USU_NOMBRES",type= String.class),
                        @ColumnResult(name="USU_DIRECCION",type= String.class),
                        @ColumnResult(name="USU_TELEFONO",type= String.class),
                        @ColumnResult(name="USU_TELEFONO_DOS",type= String.class),
                        @ColumnResult(name="USU_CORREO",type= String.class),
                        @ColumnResult(name="USU_NUMERO_DOCUMENTO",type= String.class),
                        @ColumnResult(name="USU_PASSWORD",type= String.class),
                        @ColumnResult(name="USU_TIPO_DOCUMENTO",type= Integer.class),
                        @ColumnResult(name="USU_ROL_ID",type= Integer.class),
                        @ColumnResult(name="USU_CIUDAD_ID",type= Integer.class)
                }
        )
)

@NamedStoredProcedureQuery(
        name = "SELECT_USUARIOS_BYNAME",
        procedureName = "BAC.SERVICE_REPAIR.SELECT_USUARIOS_BYNAME",
        resultSetMappings = "UsuariosByNameMapping",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USER_NAME" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)



@Entity
public class SPSUsuarioByName {
    @Id
    private Long id;
}
