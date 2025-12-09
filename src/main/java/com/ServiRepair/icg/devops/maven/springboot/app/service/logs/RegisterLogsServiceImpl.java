package com.ServiRepair.icg.devops.maven.springboot.app.service.logs;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.LogProccess;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.logs.ILogProcessRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http.dto.request.RegisterLogsRequestDto;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IRegisterLogsServiceFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class RegisterLogsServiceImpl implements IRegisterLogsServiceFacade {

    @Autowired
    ILogProcessRepository registerLogsRepository;

    @Value("${external-services.url-logs-register}")
    private String urlLogsRegister;

    @Autowired
    private WebClient webClient;
    @Override
    public Mono<RegisterLogsRequestDto> saveLogs(RegisterLogsRequestDto registerLogsRequestDto) {
       return webClient.post()
               .uri(urlLogsRegister)
               .header("content-type","application/json")
               .body(Mono.just(registerLogsRequestDto),RegisterLogsRequestDto.class)
               .retrieve()
               .bodyToMono(RegisterLogsRequestDto.class);
    }

    @Override
    public void setRegisterLogs(RegisterLogsRequestDto registerLogsRequestDto) {
        saveLogs(registerLogsRequestDto);
    }

    @Override
    public void setLog(String typelog, String message,String codeError,String descriptionError) {
setRegisterLogs(RegisterLogsRequestDto.builder()
        .apiName("Servirepair-api")
        .pathLog("api")
        .typelog(typelog)
        .log(message)
        .build());

        LogProccess logprocess = LogProccess.builder()
                .ApiName("Servirepair-api")
                .pathlog("api")
                .typelog(typelog)
                .log(message)
                .codeerror(codeError)
                .DescriptionError(descriptionError)
                .build();
        registerLogsRepository.insertLogProcess(logprocess);
    }

    private String getDate(){
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("DD-mm-yyyy hh:MM:SS");
        String dataString = format.format(date);
        return  dataString;
    }
}
