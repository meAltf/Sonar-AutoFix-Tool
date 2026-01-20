package com.alataf.sonar.autofixer.Service;

import com.alataf.sonar.autofixer.Config.sonarClientService;
import com.alataf.sonar.autofixer.DTO.sonarProperties;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

@Service
public class SonarIssueService {

    private final sonarClientService sonarClient;
    private final sonarProperties sonarProp;

    public SonarIssueService(sonarClientService sonarClient, sonarProperties sonarProp) {
        this.sonarClient = sonarClient;
        this.sonarProp = sonarProp;
    }

    public void printIssues() {
        int page = 1;

        while (true) {
            JsonNode response = sonarClient.fetchSonarIssues(sonarProp.getProjectKey(), page);

            JsonNode issues = response.get("issues");
            if (issues == null || issues.isEmpty()) {
                break;
            }

            issues.forEach(issue -> {
                System.out.println("────────────────────────────");
                System.out.println("Rule     : " + issue.get("rule").asText());
                System.out.println("Type     : " + issue.get("type").asText());
                System.out.println("Severity : " + issue.get("severity").asText());
                System.out.println("File     : " + issue.get("component").asText());
                System.out.println("Line     : " + issue.get("line"));
                System.out.println("Message  : " + issue.get("message").asText());
            });

            page++;
        }
    }
}

