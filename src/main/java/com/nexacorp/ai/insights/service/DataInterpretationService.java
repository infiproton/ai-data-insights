package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.InsightResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
class DataInterpretationService {

    private final ChatClient chatClient;
    private final PromptLoader promptLoader;

    public InsightResponse interpret(String analysisPattern, List<Map<String, Object>> rows) {
        String promptTemplate = promptLoader.loadInsightsPrompt();
        String finalPrompt = promptTemplate.replace("${data}", rows.toString())
                .replace("${pattern}", analysisPattern);

        return chatClient.prompt()
                .user(finalPrompt)
                .options(ChatOptions.builder().temperature(0.0).build())
                .call()
                .entity(InsightResponse.class);
    }
}
