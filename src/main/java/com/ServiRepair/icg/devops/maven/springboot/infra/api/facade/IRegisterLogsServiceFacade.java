package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.infra.adapters.http.dto.request.RegisterLogsRequestDto;
import reactor.core.publisher.Mono;

public interface IRegisterLogsServiceFacade {
    public Mono<RegisterLogsRequestDto> saveLogs(RegisterLogsRequestDto registerLogsRequestDto);
    void setRegisterLogs(RegisterLogsRequestDto registerLogsRequestDto);
    void setLog(String typelog, String message,String codeError,String descriptionError);
}
