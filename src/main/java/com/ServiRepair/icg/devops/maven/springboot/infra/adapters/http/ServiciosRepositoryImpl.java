package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IServiciosRepository;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ServiciosRepositoryImpl implements IServiciosRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<ServiciosDto> getServicios() throws Exception {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("SELECT_SERVICIOS_LIST");
        storedProcedureQuery.execute();

        return  storedProcedureQuery.getResultList();
    }

    @Override
    public List<ServiciosDto> getServiciosById(Long dato) throws Exception {
        return List.of();
    }

    @Override
    public List<ServiciosDto> getServiciosByName(String dato) throws Exception {
        return List.of();
    }

    @Override
    public Generic dropServiciosById(Long dato) throws Exception {
        return null;
    }

    @Override
    public Generic insServicios(ServiciosDto user) throws ServiRepairException {
        return null;
    }

    @Override
    public Generic updServicios(ServiciosDto user) throws ServiRepairException {
        return null;
    }
}
