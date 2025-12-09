package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities.Servicios;


import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;
import jakarta.persistence.*;

@SqlResultSetMapping(
        name="ServiciosByIdMapping",
        classes= @ConstructorResult(
                targetClass = ServiciosDto.class,
                columns = {

                        @ColumnResult(name="SERV_ID",type= Long.class),
                        @ColumnResult(name="SERV_TITULO",type= String.class),
                        @ColumnResult(name="SERV_DESCRIPCION",type= String.class),
                        @ColumnResult(name="SERV_OBSERVACIONES",type= String.class),
                        @ColumnResult(name="SERV_IMAGEN",type= String.class)

                }
        )
)

@NamedStoredProcedureQuery(
        name = "SELECT_SERVICIOS_BY_ID",
        procedureName = "BAC.SERVICE_REPAIR.SELECT_SERVICIOS_BY_ID",
        resultSetMappings = "ServiciosByIdMapping",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_SERV_ID" ,type= Long.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)

@Entity
public class SPSServiciosById {
    @Id
    private Long id;
}
