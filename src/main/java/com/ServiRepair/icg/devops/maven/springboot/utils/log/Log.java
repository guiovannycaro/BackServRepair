package com.ServiRepair.icg.devops.maven.springboot.utils.log;

import com.ServiRepair.icg.devops.maven.springboot.utils.log.dto.LogDto;
import com.ServiRepair.icg.devops.maven.springboot.utils.log.entities.Logs;
import com.ServiRepair.icg.devops.maven.springboot.utils.log.ILogRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


import com.ServiRepair.icg.devops.maven.springboot.utils.log.esception.LogsExeption;
import java.util.Objects;
import java.util.logging.Logger;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@Component
@Slf4j
public class Log  implements ILogRepository{
    Logger logger = Logger.getLogger("MyAppLogger");
    @Autowired
    private WebClient webClient;

    @Value("${external-services.url.logs.post}")
    private String urlLogs;


    @Value("${path.log}")
    private String pathLogs;


    @Async
    @Override
    public void sendLog(Logs request) {
   LogDto response = webClient.post().uri(urlLogs)
           .header("accept",APPLICATION_JSON_VALUE)
           .bodyValue(request)
           .retrieve()
           .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> Mono.error(new LogsExeption(
                   clientResponse.statusCode().value(), String.format("%s error from api log","5xx"))))
           .onStatus(HttpStatusCode::is4xxClientError , clientResponse -> Mono.error(new LogsExeption(
                   clientResponse.statusCode().value(), String.format("%s error from api log","4xx"))))
           .bodyToMono(LogDto.class).block();

   if(Objects.isNull(response) || Objects.isNull(response.getStatus())){
       log.error(String.format("Null response of api %s","log"));
   }else{
       if(!response.getStatus().equals(HttpStatus.OK.getReasonPhrase())){
           log.error(String.format("Null response of api %s","log",request,response.getStatus(),response.getMessage()));
       }
   }
    }

    @Override
    public void setRegister(Logs request) {

    }

    @Override
    public void setLog(String tipeLog, String message) {

    }
}
