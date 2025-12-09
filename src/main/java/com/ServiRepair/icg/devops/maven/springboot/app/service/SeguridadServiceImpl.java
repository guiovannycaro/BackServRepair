package com.ServiRepair.icg.devops.maven.springboot.app.service;


import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Login;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.ISeguridadRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.ISeguridadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeguridadServiceImpl implements ISeguridadService {

    @Autowired
    ISeguridadRepository seguridadR;

    @Override
    public boolean validarUsuarios(LoginRequestDto login) throws Exception {
        // Mapear manualmente de LoginRequestDto (API) a LoginDto (DB)


        LoginRequestDto usuarioEncontrado = seguridadR.validateUser(login);

 return true;
    }

    @Override
    public String cambiarContrasena(String usuario, String clave) throws Exception {

        seguridadR.changePassword(usuario,clave);
        return "";
    }

    @Override
    public String recordarContrasena(String usuario) throws Exception {
        seguridadR.recoverPassword(usuario);
        return "";
    }

    @Override
    public PerfilRequestDto getPerfil(String usuario) throws Exception {

        PerfilRequestDto p = seguridadR.getProfile(usuario);

       return p;
    }
}
