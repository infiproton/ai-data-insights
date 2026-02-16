package com.nexacorp.ai.insights.validation;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class SqlValidator {

    public void validateTables(ParsedSql parsedSql, DatabaseSchema schema) {

        Set<String> existingTables = schema.getTablesWithColumns().keySet();

        for (String table : parsedSql.getTables()) {
            if (!existingTables.contains(table)) {
                throw new IllegalArgumentException("Invalid table referenced in SQL: " + table);
            }
        }
    }
}
