package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities.Servicios;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name="InsertServiciosMapping",
        classes= @ConstructorResult(
                targetClass = GenericDto.class,
                columns = {
                        @ColumnResult(name="RESULT",type= Long.class),
                        @ColumnResult(name="MSG",type= String.class)

                }
        )
)

@NamedStoredProcedureQuery(
        name = "INSERT_SERVICIOS",
        procedureName = "BAC.SERVICE_REPAIR.INSERT_SERVICIOS",
        resultSetMappings = "InsertServiciosMapping",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_SERV_TITULO" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_SERV_DESCRIPCION" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_SERV_OBSERVACIONES" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_SERV_IMAGEN" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)

@Entity
public class SPIServicios {
    @Id
    private Long id;
}
