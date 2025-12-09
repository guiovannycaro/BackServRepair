package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Login;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.ISeguridadRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SeguridadRepositoryImpl implements ISeguridadRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public LoginRequestDto validateUser(LoginRequestDto login) throws Exception {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("VALIDAR_USUARIOS");
        storedProcedureQuery.setParameter("P_USER_CORREO", login.getUSU_CORREO());
        storedProcedureQuery.setParameter("P_USER_PASSWORD", login.getUSU_PASSWORD());

        storedProcedureQuery.execute();

        List<?> result = storedProcedureQuery.getResultList();
        if (result.isEmpty()) {
            return null;
        }

        return (LoginRequestDto) result.get(0);
    }

    @Override
    public UsersDto changePassword(String username, String password) throws Exception {

        return  null;
    }

    @Override
    public UsersDto recoverPassword(String username) throws Exception {

        return  null;
    }

    @Override
    public PerfilRequestDto getProfile(String username) throws Exception {

        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("OBTENER_PERFIL");
        storedProcedureQuery.setParameter("P_USER_CORREO", username);


        storedProcedureQuery.execute();

        Object result =  storedProcedureQuery.getSingleResult();
        if (result == null) {
            return null;
        }

        return (PerfilRequestDto) result;
    }
}
