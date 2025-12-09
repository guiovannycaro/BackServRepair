package com.ServiRepair.icg.devops.maven.springboot.infra.api.controller;


import com.ServiRepair.icg.devops.maven.springboot.domain.entities.ApisResponse;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.ServiciosDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.db.dto.UsersDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IServiciosService;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IUsuariosService;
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
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Tag(name = "", description = "")
@RestController // 1. Indica que la clase maneja peticiones REST
@RequestMapping("/AppAdmin/Servicios")
public class ServiciosController {
    @Autowired
IServiciosService servicioSer;

    @Operation(
            summary = "Verificar estado del servicio",
            description = "Endpoint simple para confirmar que el microservicio de reparación de servicios está en línea."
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
    public ResponseEntity<ApisResponse<List<ServiciosDto>>> saludar() {
        try {
            String descriptionError = "sUCCESSFULL";
            List<ServiciosDto>  infoDto = servicioSer.getServicioss();


            ApisResponse<List<ServiciosDto>> response = new ApisResponse<>(HttpStatus.OK.value(), descriptionError, infoDto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(
                    new ApisResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "iNTERNAL sERVER eRROR -> tHE INFORMATION WAS NOT fOUND" + e.getMessage(),
                            null));
        }

    }



}
