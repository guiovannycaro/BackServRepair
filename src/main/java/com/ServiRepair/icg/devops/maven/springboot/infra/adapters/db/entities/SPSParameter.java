package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;


import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ParameterDto;
import jakarta.persistence.*;

import java.sql.Timestamp;


@SqlResultSetMapping(name="ParametterMapping",classes ={
        @ConstructorResult(targetClass = ParameterDto.class,
                columns = {
                        @ColumnResult(name = "PRI_NOMBRE",type= String.class),
                        @ColumnResult(name = "PRI_VALOR",type= String.class)
                })
})

@NamedStoredProcedureQuery(
        name = "SELECT_PARAMETERS_EMAIL",
        procedureName = "BAC.INSERT_SERVICE.SELECT_PARAMETERS",
        resultSetMappings = "ParametterMapping",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "P_PARAMETER_NAME" ,type= Timestamp.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)

@Entity
public class SPSParameter {
    @Id
    private Long id;
}
