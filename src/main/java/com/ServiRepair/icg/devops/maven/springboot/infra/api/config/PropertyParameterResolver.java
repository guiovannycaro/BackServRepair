package com.ServiRepair.icg.devops.maven.springboot.infra.api.config;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IPropertyParameterResolver;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class PropertyParameterResolver implements IPropertyParameterResolver {

  @Value("${external-services.path-logs-register}")
  private String pathLog;

    @Value("${spring.jackson.time-zone}")
    private String timeZone;

    @Value("${fails.email.from-user}")
    private String falisEmailFronuser;


    @Value("${fails.email.to.users}")
    private String falisEmailTouser;

    @Value("${fails.email.subject}")
    private String falisEmailSubject;

    @Value("${fails.email.content}")
    private String falisEmailContent;




    @Override
    public String getPathLog() {
        return pathLog;
    }

    @Override
    public String getTimeZone() {
        return timeZone;
    }

    @Override
    public String getFailsEmailToUser() {
        return falisEmailFronuser;
    }

    @Override
    public String getFailsEmailFromUser() {
        return falisEmailTouser;
    }

    @Override
    public String getFailsEmailSubject() {
        return falisEmailSubject;
    }

    @Override
    public String getFailsEmailContent() {
        return falisEmailContent;
    }
}
