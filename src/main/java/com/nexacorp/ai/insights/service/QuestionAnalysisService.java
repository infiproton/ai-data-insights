package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.QuestionAnalysisResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionAnalysisService {
    private final PromptLoader promptLoader;
    private final ChatClient chatClient;

    public QuestionAnalysisResponse analyzeQuestion(String question) {

        String promptTemplate = promptLoader.loadSqlPrompt();

        String finalPrompt = promptTemplate.replace("${question}", question);

        return chatClient.prompt().user(finalPrompt).call().entity(QuestionAnalysisResponse.class);
    }
}
