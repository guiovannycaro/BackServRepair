package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Login;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;


public interface ISeguridadService {

    public boolean validarUsuarios(LoginRequestDto login) throws Exception;
    public String cambiarContrasena(String usuario, String clave) throws Exception;
    public String recordarContrasena(String usuario) throws Exception;
    public PerfilRequestDto getPerfil(String usuario) throws Exception;
}
