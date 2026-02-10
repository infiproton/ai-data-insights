package com.nexacorp.ai.insights.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Chart {
    private String type;
    private String title;

    @JsonProperty("xAxisField")
    private String xAxisField;

    @JsonProperty("yAxisField")
    private String yAxisField;

    private List<Map<String, Object>> data;
}
