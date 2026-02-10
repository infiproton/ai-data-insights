package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.InsightRequest;
import com.nexacorp.ai.insights.dto.InsightResponse;
import com.nexacorp.ai.insights.dto.QuestionAnalysisResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsightService {

    private final QuestionAnalysisService questionAnalysisService;
    private final JdbcTemplate jdbcTemplate;
    private final DataInterpretationService dataInterpretationService;

    public InsightResponse process(InsightRequest request) {

        QuestionAnalysisResponse analysisResponse = questionAnalysisService.analyzeQuestion(request.getQuestion());

        log.info("Generated SQL: \n{}", analysisResponse.getSql());
        log.info("Detected pattern: {}", analysisResponse.getAnalysisPattern());

        List<Map<String, Object>> rows = jdbcTemplate.queryForList(analysisResponse.getSql());

        for (Map<String, Object> row : rows) {
            log.info(row.toString());
        }

        return dataInterpretationService.interpret(analysisResponse.getAnalysisPattern(), rows);
    }

}
