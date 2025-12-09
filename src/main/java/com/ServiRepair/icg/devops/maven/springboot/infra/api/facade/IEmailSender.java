package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Email;

public interface IEmailSender {
    void sending(Email email);
}
