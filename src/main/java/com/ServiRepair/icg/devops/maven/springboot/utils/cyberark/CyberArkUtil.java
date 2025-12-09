package com.ServiRepair.icg.devops.maven.springboot.utils.cyberark;


import com.ServiRepair.icg.devops.maven.springboot.infra.api.controller.exception.ServiRepairException;
import com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.dto.RqCyberArkDto;
import com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.dto.RsCyberArkDto;
import com.ServiRepair.icg.devops.maven.springboot.utils.cyberark.exception.CyberArkException;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Objects;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Slf4j
public class CyberArkUtil {
    @Value("${external-services.cyber-ark.url}")
    private static String urlCyberArk;

    private static final String KEY_PROFILE = "spring.profiles.active";
    private static final String KEY_PASSWORD = "spring.datasource.password";
    private static final String KEY_URL = "external-services.cyber-ark.url";
    private static final String KEY_NICKNAME = "cyber-ark.key";
    public static final String ACCEPT_HEADER = "accept";

    public static void checkDatabasePassword() throws ServiRepairException {
        log.info("Init get database password");

        if (Objects.isNull(System.getProperty(KEY_PROFILE))) {
            log.warn("spring profile not found");
        }

        if (!Objects.isNull(System.getProperty(KEY_PROFILE)) &&
                (System.getProperty(KEY_PROFILE).equals("uat") ||
                        System.getProperty(KEY_PROFILE).equals("prod"))) {
            log.info("get password in CyberArk");
            System.setProperty(KEY_PASSWORD, getDatabasePassword(System.getProperty(KEY_URL)));
        }

        log.info("end get database password");
    }

    public static String getDatabasePassword(String url) throws CyberArkException {
        if (Objects.isNull(url) || Objects.isNull(System.getProperty(KEY_NICKNAME))) {
            throw new CyberArkException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Not url or key for CyberArk");
        }

        RsCyberArkDto response = WebClient.create().post().uri(url)
                .header(ACCEPT_HEADER, APPLICATION_JSON_VALUE)
                .bodyValue(RqCyberArkDto.builder()
                        .cyberArkKey(System.getProperty(KEY_NICKNAME)).build())
                .retrieve()
                .onStatus(HttpStatusCode::is5xxServerError, clientResponse ->
                        clientResponse.bodyToMono(RqCyberArkDto.class)
                                .flatMap(errorBody -> Mono.error(
                                        new CyberArkException(clientResponse.statusCode().value(),
                                                errorBody.getCyberArkKey()))))
                .onStatus(HttpStatusCode::is4xxClientError,  clientResponse ->
                        clientResponse.bodyToMono(RqCyberArkDto.class)
                                .flatMap(errorBody -> Mono.error(
                                        new CyberArkException(clientResponse.statusCode().value(),
                                                errorBody.getCyberArkKey()))))
                .bodyToMono(RsCyberArkDto.class).block();

        if (Objects.isNull(response)) {
            return Strings.EMPTY;
        }

        if (!response.getResponseCode().equals("0")) {
            throw new CyberArkException(HttpStatus.UNPROCESSABLE_ENTITY.value(),
                    response.getResponseDescription());
        }

        return response.getSecret();
    }
}
