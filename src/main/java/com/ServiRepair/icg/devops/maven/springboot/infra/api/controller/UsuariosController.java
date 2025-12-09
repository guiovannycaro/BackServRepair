package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.ApisResponse;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IUsuariosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@Tag(name = "", description = "")
@RestController // 1. Indica que la clase maneja peticiones REST
@RequestMapping("/AppAdmin/Usuarios")
public class UsuariosController {


    @Autowired
    IUsuariosService oerviceUsers;

    @Operation(
            summary = "Verificar estado del servicio",
            description = "Endpoint simple para confirmar que el microservicio de reparación de usuarios está en línea."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "API RESPONSE CODE 200",description= "API RESPONSE CODE 200",
                   content= {@Content(schema= @Schema(implementation = String.class),
                   mediaType = APPLICATION_JSON_VALUE)}),
            @ApiResponse(responseCode = "API RESPONSE CODE 200",description= "API RESPONSE CODE 200",
                  content = {@Content(schema= @Schema(implementation = String.class),
                  mediaType = APPLICATION_JSON_VALUE)}),
           @ApiResponse(responseCode = "API RESPONSE CODE 200",description= "API RESPONSE CODE 200",
                content = {@Content(schema= @Schema(implementation = String.class),
                mediaType = APPLICATION_JSON_VALUE)})

    })
    @GetMapping(value = "/ObtenerTodos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<List<UsersDto>>> saludar() {
        try {
            String descriptionError = "sUCCESSFULL";
            List<UsersDto>  infoDto = oerviceUsers.getUsuarios();


            ApisResponse<List<UsersDto>> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                 new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                         "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                         null));
        }

    }


    @GetMapping(value = "/obtenerUsuariosById", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<List<UsersDto>>> getUsersById(@RequestParam String dato) {
        try {
            String descriptionError = "sUCCESSFULL";
           Long dt = Long.parseLong(dato);
            List<UsersDto>  infoDto = oerviceUsers.getUsuariosById(dt);


            ApisResponse<List<UsersDto>> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }

    @GetMapping(value = "/obtenerUsuariosByName", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<List<UsersDto>>> getUsuariosByNombre(@RequestParam String dato) {
        try {
            String descriptionError = "sUCCESSFULL";
            List<UsersDto>  infoDto = oerviceUsers.getUsuariosByName(dato);


            ApisResponse<List<UsersDto>> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }


    @PostMapping(value = "/InsertarUsuarios", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<String>> insertarUsuarios(@RequestBody UsersDto user) {
        try {
            String descriptionError = "sUCCESSFULL";
            String  infoDto = oerviceUsers.insertUsuarios(user);
     ApisResponse<String> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }


    @PostMapping(value = "/actualizarUsuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<String>> iactualizarUsuarios(@RequestBody UsersDto user) {
        try {
            String descriptionError = "sUCCESSFULL";
            String  infoDto = oerviceUsers.updatedUsuarios(user);
            ApisResponse<String> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }

    @CrossOrigin(origins = "http://localhost:4200")
    @DeleteMapping(value = "/eliminarUsuarios")
    public ResponseEntity<ApisResponse<String>> eliminarUsuarios(@RequestParam String dato) {
        try {
            String descriptionError = "sUCCESSFULL";
            Long dt = Long.parseLong(dato);
            String  infoDto = oerviceUsers.dropUsuariosById(dt);
            ApisResponse<String> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }

    @GetMapping(value = "/GetRegistroPerfil", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<List<PerfilDto>>> getRegistroPerfil(@RequestParam String datos) {
        try {
            String descriptionError = "sUCCESSFULL";
            List<PerfilDto> infoDto = oerviceUsers.getPerfil(datos);


            ApisResponse<List<PerfilDto>> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }

}
