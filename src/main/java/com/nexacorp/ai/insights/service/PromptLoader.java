package com.nexacorp.ai.insights.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;

@Service
public class PromptLoader {

    private static final String SQL_PROMPT_PATH = "prompts/sql-prompt.st";
    private static final String INSIGHTS_PROMPT_PATH = "prompts/insights-prompt.st";

    public String loadInsightsPrompt() {
        try {
            ClassPathResource resource = new ClassPathResource(INSIGHTS_PROMPT_PATH);
            return Files.readString(resource.getFile().toPath());
        } catch (IOException e) {
            throw new RuntimeException("Failed to load insights prompt", e);
        }
    }

    public String loadSqlPrompt() {
        try {
            ClassPathResource resource = new ClassPathResource(SQL_PROMPT_PATH);
            return Files.readString(resource.getFile().toPath());
        } catch (IOException e) {
            throw new RuntimeException("Failed to load SQL prompt", e);
        }
    }
}
