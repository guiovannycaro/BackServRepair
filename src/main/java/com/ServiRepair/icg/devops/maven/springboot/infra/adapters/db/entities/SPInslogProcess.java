package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.entities;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.InsertDto;
import jakarta.persistence.*;

import java.sql.Timestamp;


@SqlResultSetMapping(name="resultMappingInsert",classes ={
        @ConstructorResult(targetClass = InsertDto.class,
                columns = {
                    @ColumnResult(name = "ROW_AFFECT",type= String.class)
                })
  })

@NamedStoredProcedureQuery(
        name = "Insert_Log_Process",
        procedureName = "INSERT_LOG_PROCESS",
        resultSetMappings = "resultMappingInsert",
        parameters = {
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "DATE" ,type= Timestamp.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "REQUEST" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "RESPONSE" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.IN,name= "STATUS" ,type= String.class),
                @StoredProcedureParameter(mode=ParameterMode.REF_CURSOR,name= "C_DATASET" ,type= void.class),
        }

)


@Entity
public class SPInslogProcess {
    @Id
    private Long LogId;
}
