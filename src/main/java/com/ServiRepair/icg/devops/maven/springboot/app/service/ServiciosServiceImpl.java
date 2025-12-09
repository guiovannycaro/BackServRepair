package com.ServiRepair.icg.devops.maven.springboot.app.service;


import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IServiciosRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IServiciosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ServiciosServiceImpl  implements IServiciosService {

    @Autowired
    IServiciosRepository servicioRepository;

    @Override
    public List<ServiciosDto> getServicioss() throws ServiRepairException {
        try {
            List<ServiciosDto> users = servicioRepository.getServicios();
            if (users == null || users.isEmpty()) {
                ServiciosDto messageDto = new ServiciosDto();
                messageDto.getServID();
                return Collections.singletonList(messageDto);
            }
            return users;
        } catch (ServiRepairException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiRepairException(500, "Eror :", e);
        }
    }

    @Override
    public List<ServiciosDto> getServiciossById(Long dato) throws ServiRepairException {
        return List.of();
    }

    @Override
    public List<ServiciosDto> getServiciossByName(String dato) throws ServiRepairException {
        return List.of();
    }

    @Override
    public String insertServicios(ServiciosDto data) throws ServiRepairException {
        return "";
    }

    @Override
    public String updateServicios(ServiciosDto data) throws ServiRepairException {
        return "";
    }

    @Override
    public String dropServiciosById(ServiciosDto data) throws ServiRepairException {
        return "";
    }
}
