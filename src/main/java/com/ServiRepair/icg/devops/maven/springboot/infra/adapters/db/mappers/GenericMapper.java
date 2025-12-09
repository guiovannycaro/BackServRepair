package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.mappers;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;

public class GenericMapper {
    private GenericMapper() {
    }


    public static Generic mapToGeneric(GenericDto dto) {
        if (dto == null) {
            return null;
        }
        return Generic.builder()
                .msg(dto.getMsg())
                .result(dto.getResult())
                .build();
    }
}
