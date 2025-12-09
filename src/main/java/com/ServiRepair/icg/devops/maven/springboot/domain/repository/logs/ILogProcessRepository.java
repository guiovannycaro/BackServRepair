package com.ServiRepair.icg.devops.maven.springboot.domain.repository.logs;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.domain.entities.LogProccess;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.InsertDto;

public interface ILogProcessRepository {
    Generic insertLogProcess(LogProccess logProccess);
}
