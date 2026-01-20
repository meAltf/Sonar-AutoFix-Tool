package com.alataf.sonar.autofixer.Config;

import com.alataf.sonar.autofixer.DTO.sonarProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient sonarWebClient(sonarProperties sonarProp) {
        return WebClient.builder()
                .baseUrl(sonarProp.getUrl())
                .defaultHeaders(httpHeaders ->
                        httpHeaders.setBasicAuth(sonarProp.getToken(), "")
                ).build();
    }
}
