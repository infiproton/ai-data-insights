package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.InsightRequest;
import com.nexacorp.ai.insights.dto.InsightResponse;
import com.nexacorp.ai.insights.dto.QuestionAnalysisResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsightService {

    private final QuestionAnalysisService questionAnalysisService;

    public InsightResponse process(InsightRequest request) {

        QuestionAnalysisResponse analysisResponse = questionAnalysisService.analyzeQuestion(request.getQuestion());

        log.info("Generated SQL: \n{}", analysisResponse.getSql());

        return new InsightResponse("to be implemented");
    }

}
