package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Parameters;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IParameterRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ParameterDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.mappers.ParametersMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.transaction.Transactional;

import java.util.List;

public class ParameterRepositoryImpl implements IParameterRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Parameters getParameter(String name) {
        StoredProcedureQuery storedProcedureQuery =
         entityManager.createNamedStoredProcedureQuery("SELECT_PARAMETERS_EMAIL");
        storedProcedureQuery.setParameter("P_PARAMETER_NAME",name);
        storedProcedureQuery.execute();

        List<ParameterDto> resultList = storedProcedureQuery.getResultList();
        return ParametersMapper.mapToParameter(resultList);
    }
}
