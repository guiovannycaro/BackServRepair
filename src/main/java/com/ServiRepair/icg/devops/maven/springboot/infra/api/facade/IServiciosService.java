package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

import java.util.List;

public interface IServiciosService {

    public List<ServiciosDto> getServicioss() throws ServiRepairException;
    public List<ServiciosDto> getServiciossById(Long dato) throws ServiRepairException;
    public List<ServiciosDto> getServiciossByName(String dato) throws ServiRepairException;


    String insertServicios( ServiciosDto data )throws ServiRepairException;
    String updateServicios(ServiciosDto data) throws ServiRepairException;
    String dropServiciosById(ServiciosDto data) throws ServiRepairException;
}
