package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.mappers;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Parameters;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ParameterDto;

import java.util.List;

public class ParametersMapper {

    public static Parameters mapToParameter(List<ParameterDto> parametersDtos){
        if(parametersDtos.isEmpty()){
            return Parameters.builder().build();
        }

        return parametersDtos.stream().map(parameterDto -> Parameters.builder()
                .priNombre(parameterDto.getPriNombre())
                .priValor(parameterDto.getPriValor())
                .build()).toList().get(0);

    }
}
