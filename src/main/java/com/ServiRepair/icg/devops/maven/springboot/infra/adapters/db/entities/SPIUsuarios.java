package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name="InsertUsuariosMapping",
        classes= @ConstructorResult(
                targetClass = GenericDto.class,
                columns = {
                        @ColumnResult(name="RESULT",type= Long.class),
                        @ColumnResult(name="MSG",type= String.class)

                }
        )
)

@NamedStoredProcedureQuery(
        name = "INSERT_USUARIOS",
        procedureName = "BAC.SERVICE_REPAIR.INSERT_USUARIOS",
        resultSetMappings = "InsertUsuariosMapping",
        parameters = {

                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_NOMBRES" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_DIRECCION" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_TELEFONO" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_TELEFONO_DOS" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_CORREO" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_NUMERO_DOCUMENTO" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_PASSWORD" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_TIPO_DOCUMENTO" ,type= Integer.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_ROL_ID" ,type= Integer.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_USU_CIUDAD_ID" ,type= Integer.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)

@Entity
public class SPIUsuarios {
    @Id
    private Long id;
}
