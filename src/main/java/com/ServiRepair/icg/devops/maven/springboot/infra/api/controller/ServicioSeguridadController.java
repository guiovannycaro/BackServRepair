package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller;


import com.ServiRepair.icg.devops.maven.springboot.domain.entities.ApisResponse;
import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Login;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.LoginRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.dto.request.PerfilRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.ISeguridadService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@Tag(name = "", description = "")
@CrossOrigin(origins = "http://localhost:4200")
@RestController // 1. Indica que la clase maneja peticiones REST
@RequestMapping("/AppAdmin/seguridad")
public class ServicioSeguridadController {

    @Autowired
    ISeguridadService serviceSG;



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
    @PostMapping(value = "/Autenticacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<Boolean>> autenticar(@RequestBody LoginRequestDto login) {
        try {
            String descriptionError = "sUCCESSFULL";
            boolean  infoDto = serviceSG.validarUsuarios(login);


            ApisResponse<Boolean> response = ApisResponse.<Boolean>builder()
                    .codeError(HttpStatus.OK.value())
                    .message("SUCCESSFUL")
                    .data(infoDto)
                    .build();

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }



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
    @GetMapping(value = "/GetRol", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApisResponse<PerfilRequestDto>> autenticar(@RequestParam String datos) {
        try {
            String descriptionError = "sUCCESSFULL";
            PerfilRequestDto infoDto = serviceSG.getPerfil(datos);


            ApisResponse<PerfilRequestDto> response = ApisResponse.<PerfilRequestDto>builder()
                    .codeError(HttpStatus.OK.value())
                    .message("SUCCESSFUL")
                    .data(infoDto)
                    .build();

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }




}
