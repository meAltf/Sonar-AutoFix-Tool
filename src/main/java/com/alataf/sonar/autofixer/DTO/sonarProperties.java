package com.alataf.sonar.autofixer.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "sonar")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class sonarProperties {

    private String url;
    private String token;
    private String projectKey;
}
