package com.nexacorp.ai.insights.validation;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class SqlValidator {

    public void validateSafety(ParsedSql parsedSql) {

        // Rule 1: Only SELECT allowed
        if (!"PLAINSELECT".equals(parsedSql.getStatementType())) {
            throw new IllegalArgumentException("Only SELECT statements are allowed.");
        }

        // Rule 2: Must explicitly project columns
        if (parsedSql.getColumns().isEmpty()) {
            throw new IllegalArgumentException(
                    "Query must explicitly select columns. SELECT * is not allowed."
            );
        }

        // Rule 3: No LIMIT
        if (parsedSql.getHasLimit()) {
            throw new IllegalArgumentException("LIMIT clause is not allowed.");
        }
    }

    public void validateColumns(ParsedSql parsedSql, DatabaseSchema schema) {
        Set<String> referencedTables = parsedSql.getTables();
        Map<String, List<String>> schemaTables = schema.getTablesWithColumns();

        Set<String> validColumns = new HashSet<>();

        // Collect columns from referenced tables
        for (String table : referencedTables) {
            List<String> columns = schemaTables.get(table);
            if (columns != null) {
                validColumns.addAll(columns);
            }
        }

        // Validate each referenced column
        for (String column : parsedSql.getColumns()) {
            if (!validColumns.contains(column)) {
                throw new IllegalArgumentException("Invalid column referenced in SQL: " + column);
            }
        }
    }


    public void validateTables(ParsedSql parsedSql, DatabaseSchema schema) {

        Set<String> existingTables = schema.getTablesWithColumns().keySet();

        for (String table : parsedSql.getTables()) {
            if (!existingTables.contains(table)) {
                throw new IllegalArgumentException("Invalid table referenced in SQL: " + table);
            }
        }
    }
}
