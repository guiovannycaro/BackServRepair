package com.ServiRepair.icg.devops.maven.springboot.app.service;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IUsuariosRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IUsuariosService;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IRegisterLogsServiceFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UsuariosServiceImpl implements IUsuariosService {

    @Autowired
    IUsuariosRepository usuariosRepository;

    @Autowired
    IRegisterLogsServiceFacade registerLogsServiceFacade;

    @Override
    public List<UsersDto> getUsuarios() throws ServiRepairException {
        try {
            List<UsersDto> users = usuariosRepository.getUsuarios();
            if (users == null || users.isEmpty()) {
                UsersDto messageDto = new UsersDto();
                messageDto.getUsuNOMBRES();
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
    public List<UsersDto> getUsuariosById(Long dato) throws ServiRepairException {
        try {
            List<UsersDto> users = usuariosRepository.getUsuariosById(dato);
            if (users == null || users.isEmpty()) {
                UsersDto messageDto = new UsersDto();
                messageDto.getUsuNOMBRES();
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
    public List<UsersDto> getUsuariosByName(String dato) throws ServiRepairException {
        try {
            List<UsersDto> users = usuariosRepository.getUsuariosByName(dato);
            if (users == null || users.isEmpty()) {
                UsersDto messageDto = new UsersDto();
                messageDto.getUsuNOMBRES();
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
    public String dropUsuariosById(Long dato) throws ServiRepairException {
        String rpt="";
      try{
            Generic ansewerUser = usuariosRepository.dropUserById(dato);
            rpt = ansewerUser.getMsg();
            return rpt;
        }catch(ServiRepairException e){
            throw e;
        }catch (Exception e) {
            throw new ServiRepairException(500, "Eror :", e);
        }
    }

    @Override
    public List<PerfilDto> getPerfil(String perfil) {
        List<PerfilDto> perfilUser  = usuariosRepository.getPerfilUsuario(perfil);
        if (perfilUser == null || perfilUser.isEmpty()) {


        }
        return perfilUser;

    }

    @Override
    public String insertUsuarios(UsersDto user) throws ServiRepairException {
        String respuesta = "";

        Generic rptUser = usuariosRepository.insUsuarios(user);
        respuesta = rptUser.getMsg();
        return respuesta;
    }


    @Override
    public String updatedUsuarios(UsersDto user) throws ServiRepairException {
        String respuesta = "";

        Generic rptUser = usuariosRepository.updUsuarios(user);
        respuesta = rptUser.getMsg();
        return respuesta;
    }


}
