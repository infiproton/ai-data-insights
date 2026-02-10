package com.nexacorp.ai.insights.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class InsightResponse {
    private String summary;
    private List<String> findings;
    private List<String> recommendations;

    private Chart chart;
}
