package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import com.nexacorp.ai.insights.dto.QuestionAnalysisResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionAnalysisService {
    private final PromptLoader promptLoader;
    private final ChatClient chatClient;
    private final CachedSchemaReader schemaReader;

    public QuestionAnalysisResponse analyzeQuestion(String question) {

        String promptTemplate = promptLoader.loadSqlPrompt();

        DatabaseSchema schema = schemaReader.getSchema();

        String finalPrompt = promptTemplate.replace("${schema}", schema.toString())
                .replace("${question}", question);

        log.info("Final Prompt:\n{}", finalPrompt);

        return chatClient.prompt().user(finalPrompt)
                .options(ChatOptions.builder().temperature(0.0).build())
                .call()
                .entity(QuestionAnalysisResponse.class);
    }
}
