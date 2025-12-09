package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Generic;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IUsuariosRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.mappers.GenericMapper;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.GenericDto;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import jakarta.persistence.EntityManager;

import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl implements IUsuariosRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<UsersDto> getUsuarios() throws Exception {

        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("SELECT_USUARIOS_LIST");
        storedProcedureQuery.execute();

        return  storedProcedureQuery.getResultList();

        }

    @Override
    public List<UsersDto> getUsuariosById(Long dato) throws Exception {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("SELECT_USUARIOS_BYID");
        storedProcedureQuery.setParameter("P_USER_ID", dato);
        storedProcedureQuery.execute();


        return storedProcedureQuery.getResultList();
    }

    @Override
    public List<UsersDto> getUsuariosByName(String dato) throws Exception {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("SELECT_USUARIOS_BYNAME");
        storedProcedureQuery.setParameter("P_USER_NAME", dato);
        storedProcedureQuery.execute();


        return storedProcedureQuery.getResultList();
    }



    @Override
    public List<PerfilDto> getPerfilUsuario(String perfil) {

        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("PERFIL_USUARIO");
        storedProcedureQuery.setParameter("P_USER_CORREO", perfil);
        storedProcedureQuery.execute();


        return storedProcedureQuery.getResultList();


    }

    @Override
    public Generic insUsuarios(UsersDto dato) throws ServiRepairException {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("INSERT_USUARIOS");
        storedProcedureQuery.setParameter("P_USU_NOMBRES", dato.getUsuNOMBRES());
        storedProcedureQuery.setParameter("P_USU_DIRECCION", dato.getUsuDIRECCION());
        storedProcedureQuery.setParameter("P_USU_TELEFONO", dato.getUsuTELEFONO());
        storedProcedureQuery.setParameter("P_USU_TELEFONO_DOS", dato.getUsuTELEFONO_DOS());
        storedProcedureQuery.setParameter("P_USU_CORREO", dato.getUsuCORREO());
        storedProcedureQuery.setParameter("P_USU_NUMERO_DOCUMENTO", dato.getUsuNUMERO_DOCUMENTO());
        storedProcedureQuery.setParameter("P_USU_PASSWORD", dato.getUsuPASSWORD());
        storedProcedureQuery.setParameter("P_USU_TIPO_DOCUMENTO", dato.getUsuTIPO_DOCUMENTO());
        storedProcedureQuery.setParameter("P_USU_ROL_ID", dato.getUsuROL_ID());
        storedProcedureQuery.setParameter("P_USU_CIUDAD_ID", dato.getUsuCIUDAD_ID());

        storedProcedureQuery.execute();

        GenericDto result = (GenericDto) storedProcedureQuery.getSingleResult();
        if(result.getResult() == -1){
            throw new ServiRepairException(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error insertando datos en la tabla" + result.getMsg(),
                    null
            );
        }
        return GenericMapper.mapToGeneric(result);
    }


    @Override
    public Generic updUsuarios(UsersDto dato) throws ServiRepairException {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("UPDATED_USUARIOS");
        storedProcedureQuery.setParameter("P_USU_ID", dato.getUsuID());
        storedProcedureQuery.setParameter("P_USU_NOMBRES", dato.getUsuNOMBRES());
        storedProcedureQuery.setParameter("P_USU_DIRECCION", dato.getUsuDIRECCION());
        storedProcedureQuery.setParameter("P_USU_TELEFONO", dato.getUsuTELEFONO());
        storedProcedureQuery.setParameter("P_USU_TELEFONO_DOS", dato.getUsuTELEFONO_DOS());
        storedProcedureQuery.setParameter("P_USU_CORREO", dato.getUsuCORREO());
        storedProcedureQuery.setParameter("P_USU_NUMERO_DOCUMENTO", dato.getUsuNUMERO_DOCUMENTO());
        storedProcedureQuery.setParameter("P_USU_PASSWORD", dato.getUsuPASSWORD());
        storedProcedureQuery.setParameter("P_USU_TIPO_DOCUMENTO", dato.getUsuTIPO_DOCUMENTO());
        storedProcedureQuery.setParameter("P_USU_ROL_ID", dato.getUsuROL_ID());
        storedProcedureQuery.setParameter("P_USU_CIUDAD_ID", dato.getUsuCIUDAD_ID());

        storedProcedureQuery.execute();

        GenericDto result = (GenericDto) storedProcedureQuery.getSingleResult();
        if(result.getResult() == -1){
            throw new ServiRepairException(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error insertando datos en la tabla" + result.getMsg(),
                    null
            );
        }
        return GenericMapper.mapToGeneric(result);
    }

    @Override
    public Generic dropUserById(Long dato) throws Exception {
        StoredProcedureQuery storedProcedureQuery =
                entityManager.createNamedStoredProcedureQuery("DROP_USUARIOS_BYID");
        storedProcedureQuery.setParameter("P_USER_ID", dato);
        storedProcedureQuery.execute();

        GenericDto result = (GenericDto) storedProcedureQuery.getSingleResult();
        if(result.getResult() == -1){
            throw new ServiRepairException(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error insertando datos en la tabla" + result.getMsg(),
                    null
            );
        }
        return GenericMapper.mapToGeneric(result);
    }

}
