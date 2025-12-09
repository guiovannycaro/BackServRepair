package com.ServiRepair.icg.devops.maven.springboot.domain.repository;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

import java.util.List;

public interface IUsuariosRepository {
    public List<UsersDto> getUsuarios() throws Exception;
    public List<UsersDto> getUsuariosById(Long dato) throws Exception;
    public List<UsersDto> getUsuariosByName(String dato) throws Exception;
    Generic dropUserById(Long dato) throws Exception;
    public List<PerfilDto> getPerfilUsuario(String perfil);

    Generic insUsuarios(UsersDto user)throws ServiRepairException;
    Generic updUsuarios(UsersDto user)throws ServiRepairException;
}
