package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

import java.util.List;

public interface IUsuariosService {

    public List<UsersDto> getUsuarios() throws ServiRepairException;
    public List<UsersDto> getUsuariosById(Long dato) throws ServiRepairException;
    public List<UsersDto> getUsuariosByName(String dato) throws ServiRepairException;

    public List<PerfilDto>  getPerfil(String perfil);
    String insertUsuarios( UsersDto user )throws ServiRepairException;
    String updatedUsuarios(UsersDto user) throws ServiRepairException;
    String dropUsuariosById(Long dato) throws ServiRepairException;
}
