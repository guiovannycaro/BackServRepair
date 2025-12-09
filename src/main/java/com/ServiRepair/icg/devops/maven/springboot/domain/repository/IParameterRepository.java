package com.ServiRepair.icg.devops.maven.springboot.domain.repository;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Parameters;

public interface IParameterRepository {
    public Parameters getParameter(String name);
}
