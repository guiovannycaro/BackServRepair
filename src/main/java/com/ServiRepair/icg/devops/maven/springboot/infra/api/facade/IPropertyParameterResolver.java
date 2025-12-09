package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

public interface IPropertyParameterResolver {
    String getPathLog();
    String getTimeZone();
    String getFailsEmailToUser();
    String getFailsEmailFromUser();
    String getFailsEmailSubject();
    String getFailsEmailContent();
}
