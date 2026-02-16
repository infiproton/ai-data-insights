package com.nexacorp.ai.insights.validation;

import com.nexacorp.ai.insights.service.CachedSchemaReader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class SqlValidatorTest {

    @Autowired
    private SqlParsingService parsingService;

    @Autowired
    private SqlValidator sqlValidator;

    @Autowired
    private CachedSchemaReader schemaReader;

    @Test
    void validTableShouldPass() {
        String sql = """
            SELECT region, SUM(amount)
            FROM orders
            GROUP BY region
        """;
        ParsedSql parsed = parsingService.parse(sql);
        sqlValidator.validateTables(parsed, schemaReader.getSchema());
    }

    @Test
    void invalidTableShouldFail() {
        String sql = """
            SELECT region
            FROM non_existing_table
        """;
        ParsedSql parsed = parsingService.parse(sql);
        assertThrows(IllegalArgumentException.class, () ->
                sqlValidator.validateTables(parsed, schemaReader.getSchema()));
    }
}
