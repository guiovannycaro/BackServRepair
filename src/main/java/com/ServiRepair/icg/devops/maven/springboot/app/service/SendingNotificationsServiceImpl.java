package com.ServiRepair.icg.devops.maven.springboot.app.service;
import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Email;
import com.ServiRepair.icg.devops.maven.springboot.domain.entities.Parameters;
import com.ServiRepair.icg.devops.maven.springboot.domain.repository.IParameterRepository;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IEmailSender;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.IPropertyParameterResolver;
import com.ServiRepair.icg.devops.maven.springboot.infra.api.facade.ISendingNotificationService;
import com.ServiRepair.icg.devops.maven.springboot.utils.log.Log;
import org.springframework.beans.factory.annotation.Autowired;

public class SendingNotificationsServiceImpl implements ISendingNotificationService {

    @Autowired
    private IParameterRepository parameterRepository;

    @Autowired
    private IPropertyParameterResolver propertyParameterResolver;


    @Autowired(required = false)
    private IEmailSender emailSender;

    @Autowired
    private Log log;

    @Override
    public String sendNotification() throws ServiRepairException {
        try {
            if (emailSender != null) {
                Parameters fromParam = parameterRepository.getParameter(propertyParameterResolver.getFailsEmailFromUser());
                Parameters toParam = parameterRepository.getParameter(propertyParameterResolver.getFailsEmailToUser());
                Parameters subjectParam = parameterRepository.getParameter(propertyParameterResolver.getFailsEmailSubject());
                Parameters contentParam = parameterRepository.getParameter(propertyParameterResolver.getFailsEmailContent());

                if (!fromParam.getPriValor().trim().isEmpty() && !toParam.getPriValor().trim().isEmpty()
                        && !subjectParam.getPriValor().trim().isEmpty()
                        && !contentParam.getPriValor().trim().isEmpty()) {


                    String[] emailValues = toParam.getPriValor().split(";");
                    emailSender.sending(new Email(fromParam.getPriValor(), emailValues, subjectParam.getPriValor(), contentParam.getPriValor(), false));
                } else {
                    return "Incomplete notification parameters";
                }
            } else {
                return "The email sender is not configures";
            }

        } catch (Exception e) {

            throw new ServiRepairException(
                    500, "Error: ",
                    e
            );
        }
        return "Notification sent successfully";
    }

}
