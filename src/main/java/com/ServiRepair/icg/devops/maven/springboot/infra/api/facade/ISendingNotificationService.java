package com.ServiRepair.icg.devops.maven.springboot.infra.api.facade;

import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;

public interface ISendingNotificationService {
    public String sendNotification() throws ServiRepairException;
}
