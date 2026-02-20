package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.InsightRequest;
import com.nexacorp.ai.insights.dto.InsightResponse;
import com.nexacorp.ai.insights.dto.QuestionAnalysisResponse;
import com.nexacorp.ai.insights.validation.ParsedSql;
import com.nexacorp.ai.insights.validation.SqlParsingService;
import com.nexacorp.ai.insights.validation.SqlValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsightService {

    private final QuestionAnalysisService questionAnalysisService;
    private final JdbcTemplate jdbcTemplate;
    private final DataInterpretationService dataInterpretationService;

    private final CachedSchemaReader schemaReader;
    private final SqlParsingService parsingService;
    private final SqlValidator sqlValidator;

    public InsightResponse process(InsightRequest request) {

        QuestionAnalysisResponse analysisResponse = questionAnalysisService.analyzeQuestion(request.getQuestion());

        String sql = analysisResponse.getSql();

        log.info("isAnalytical received from LLM: {}", analysisResponse.getIsAnalytical());
        if (!analysisResponse.getIsAnalytical()) {
            return new InsightResponse(
                    "This question is too vague to analyze. " +
                            "Please ask a specific analytical business question.",
                    Collections.emptyList(), Collections.emptyList(), null
            );
        }

        log.info("Generated SQL: \n{}", sql);
        log.info("Detected pattern: {}", analysisResponse.getAnalysisPattern());

        ParsedSql parsedSql = parsingService.parse(sql);
        sqlValidator.validateTables(parsedSql, schemaReader.getSchema());
        sqlValidator.validateColumns(parsedSql, schemaReader.getSchema());
        sqlValidator.validateSafety(parsedSql);

        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);

        for (Map<String, Object> row : rows) {
            log.info(row.toString());
        }

        return dataInterpretationService.interpret(analysisResponse.getAnalysisPattern(), rows);
    }

}
