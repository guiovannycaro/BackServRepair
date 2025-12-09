package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.repository;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.domain.entities.LogProccess;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.logs.ILogProcessRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.mappers.GenericMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

@Component
public class SPInslogProcessRepository implements ILogProcessRepository {
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Function that communicates with the database to insert into the NIB_LOG_PROCESS table
     *
     * @param logProcess Entity object that contains the data to be saved
     * @return Returns a generic object containing the state and message returned by the database.
     */
    @Override
    @Transactional
    public Generic insertLogProcess(LogProccess logProcess) {
        StoredProcedureQuery storedProcedureQuery = entityManager.createNamedStoredProcedureQuery("INSERT_LOG_PROCESS");
        storedProcedureQuery.setParameter("P_MSG_REQUEST", logProcess.getDescriptionError());
        storedProcedureQuery.setParameter("P_STATUS", logProcess.getCodeerror());
        storedProcedureQuery.setParameter("P_DESCRIPTION_ERROR", logProcess.getDescriptionError());
        storedProcedureQuery.setParameter("P_RESPONSE", logProcess.getDescriptionError());
        storedProcedureQuery.execute();
        return GenericMapper.mapToGeneric((GenericDto) storedProcedureQuery.getSingleResult());
    }
}
