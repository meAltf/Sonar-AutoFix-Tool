package com.alataf.sonar.autofixer.Config;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class sonarClientService {

    private final WebClient webClient;

    public JsonNode fetchSonarIssues(String projectKey, int page) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/issues/search")
                        .queryParam("componentKeys", projectKey)
                        .queryParam("types", "CODE_SMELL,BUG,VULNERABILITY")
                        .queryParam("ps", 100)
                        .queryParam("p", page)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();
    }
}
