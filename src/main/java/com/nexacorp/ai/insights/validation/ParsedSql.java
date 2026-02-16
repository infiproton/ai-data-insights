package com.nexacorp.ai.insights.validation;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class ParsedSql {
    private final String statementType;
    private final Set<String> tables;
    private final Set<String> columns;
    private final Boolean hasLimit;
}
