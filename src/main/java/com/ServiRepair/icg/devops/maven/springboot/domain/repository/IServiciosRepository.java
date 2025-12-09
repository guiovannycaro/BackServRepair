package com.ServiRepair.icg.devops.maven.springboot.domain.repository;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

import java.util.List;

public interface IServiciosRepository {

    public List<ServiciosDto> getServicios() throws Exception;
    public List<ServiciosDto> getServiciosById(Long dato) throws Exception;
    public List<ServiciosDto> getServiciosByName(String dato) throws Exception;
    Generic dropServiciosById(Long dato) throws Exception;


    Generic insServicios(ServiciosDto user)throws ServiRepairException;
    Generic updServicios(ServiciosDto user)throws ServiRepairException;
}
