package com.ServiRepair.icg.devops.maven.springboot.domain.repository;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Login;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;

public  interface ISeguridadRepository {
    public LoginRequestDto validateUser(LoginRequestDto login) throws Exception;
    public UsersDto changePassword(String username, String password) throws Exception;
    public UsersDto recoverPassword(String username) throws Exception;
    public PerfilRequestDto getProfile(String username) throws Exception;
}
