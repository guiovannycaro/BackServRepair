package com.ServiRepair.icg.devops.maven.springboot.utils.log;

import com.ServiRepair.icg.devops.maven.springboot.utils.log.entities.Logs;

public interface ILogRepository {
    void sendLog(Logs request);
    void setRegister(Logs request);
    void setLog(String tipeLog,String message);
}
