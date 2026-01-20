package com.alataf.sonar.autofixer.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class sonarIssue {

    private String rule;
    private String severity;
    private String message;
    private String component;
    private Integer line;
    private String type;
}
