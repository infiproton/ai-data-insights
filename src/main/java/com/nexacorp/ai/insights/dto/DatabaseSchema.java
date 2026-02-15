package com.nexacorp.ai.insights.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class DatabaseSchema {

    private final Map<String, List<String>> tablesWithColumns;
    private final Map<String, String> relationships;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Tables:\n");

        tablesWithColumns.forEach((table, columns) -> {
            sb.append(table)
                    .append("(")
                    .append(String.join(", ", columns))
                    .append(")\n");
        });

        sb.append("\nRelationships:\n");
        relationships.forEach((source, target) -> {
            sb.append(source)
                    .append(" -> ")
                    .append(target)
                    .append("\n");
        });

        return sb.toString();
    }
}
