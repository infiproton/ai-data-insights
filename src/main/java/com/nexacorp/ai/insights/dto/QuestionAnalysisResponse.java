package com.nexacorp.ai.insights.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuestionAnalysisResponse {
    private Boolean isAnalytical;
    private String sql;
    private String analysisPattern;
}
