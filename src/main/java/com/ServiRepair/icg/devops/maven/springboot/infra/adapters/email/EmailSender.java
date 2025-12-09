package com.ServiRepair.icg.devops.maven.springboot.infra.adapters.email;

import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Email;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.config.PropertyParameterResolver;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IEmailSender;
import com.ServiRepair.icg.devops.maven.springboot.utils.log.Log;
import com.sun.xml.messaging.saaj.packaging.mime.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="email.enabled" ,havingValue="true" ,matchIfMissing = true)
public class EmailSender implements IEmailSender {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private Log log;

    @Autowired
    private PropertyParameterResolver propertyParameterResolver;

    @Override
    public void sending(Email email) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper help = new MimeMessageHelper(message, true);
            help.setFrom(email.getFrom().trim());
            help.setTo(email.getTo());
            help.setSubject(email.getSubject());
            help.setText(email.getBody());

            mailSender.send(message);
            log.setLog(""+HttpStatus.OK.value(),"The email was sent correctly to the address");
        }catch(MailException  e){
            log.setLog(""+HttpStatus.INTERNAL_SERVER_ERROR.value(),"An error ocurred,sendin email" + e.getMessage());
        }catch(Exception e){
            log.setLog(""+HttpStatus.INTERNAL_SERVER_ERROR.value(),"An error ocurred,sendin email" + e.getMessage());
        }

    }
}
