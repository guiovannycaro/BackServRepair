package com.ServiRepair.icg.devops.maven.springboot;


import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.CyberArkUtil;
import com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.exception.CyberArkException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = "http://localhost:4200")
public class ServiRepairApplication{
    public static void main(String[] args) throws ServiRepairException {
        CyberArkUtil.checkDatabasePassword();
        SpringApplication.run(ServiRepairApplication.class,args);
    }
}