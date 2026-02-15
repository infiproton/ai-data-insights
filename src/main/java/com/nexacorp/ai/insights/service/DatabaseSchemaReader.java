package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DatabaseSchemaReader {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseSchema getSchema() {
        System.out.println("Reading schema from database...");

        Map<String, List<String>> tables = getTablesWithColumns();
        Map<String, String> relations = getRelationships();
        return new DatabaseSchema(tables, relations);
    }

    private Map<String, List<String>> getTablesWithColumns() {
        List<String> tableNames = jdbcTemplate.queryForList("""
                SELECT table_name
                FROM information_schema.tables
                WHERE table_schema = 'public'
                AND table_type = 'BASE TABLE'
                """, String.class);

        Map<String, List<String>> result = new LinkedHashMap<>();
        for (String table : tableNames) {
            List<String> columns = jdbcTemplate.queryForList("""
                    SELECT column_name
                    FROM information_schema.columns
                    WHERE table_name = ?
                    """, String.class, table);

            result.put(table, columns);
        }

        return result;
    }

    private Map<String, String> getRelationships() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList("""
                SELECT
                    tc.table_name AS source_table,
                    kcu.column_name AS source_column,
                    ccu.table_name AS target_table,
                    ccu.column_name AS target_column
                FROM information_schema.table_constraints tc
                JOIN information_schema.key_column_usage kcu
                  ON tc.constraint_name = kcu.constraint_name
                JOIN information_schema.constraint_column_usage ccu
                  ON ccu.constraint_name = tc.constraint_name
                WHERE tc.constraint_type = 'FOREIGN KEY'
                """);

        Map<String, String> result = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            String source = row.get("source_table") + "." + row.get("source_column");
            String target = row.get("target_table") + "." + row.get("target_column");
            result.put(source, target);
        }

        return result;
    }
}
