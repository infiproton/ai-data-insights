package com.nexacorp.ai.insights.validation;

import com.nexacorp.ai.insights.service.CachedSchemaReader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class SqlValidatorTest {

    @Autowired
    private SqlParsingService parsingService;

    @Autowired
    private SqlValidator sqlValidator;

    @Autowired
    private CachedSchemaReader schemaReader;

    @Test
    void validSelectShouldPass() {
        String sql = """
            SELECT region, SUM(amount)
            FROM orders
            GROUP BY region
        """;
        ParsedSql parsed = parsingService.parse(sql);
        // Should NOT throw
        sqlValidator.validateSafety(parsed);
    }

    @Test
    void nonSelectStatementShouldFail() {
        String sql = """
            DELETE FROM orders
        """;
        ParsedSql parsed = parsingService.parse(sql);
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> sqlValidator.validateSafety(parsed)
        );
        assertTrue(ex.getMessage().contains("Only SELECT"));
    }

    @Test
    void selectStarShouldFail() {
        String sql = """
            SELECT *
            FROM orders
        """;
        ParsedSql parsed = parsingService.parse(sql);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> sqlValidator.validateSafety(parsed)
        );

        assertTrue(ex.getMessage().contains("SELECT *"));
    }

    @Test
    void limitClauseShouldFail() {
        String sql = """
            SELECT region, SUM(amount)
            FROM orders
            GROUP BY region
            LIMIT 5
        """;
        ParsedSql parsed = parsingService.parse(sql);
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> sqlValidator.validateSafety(parsed)
        );
        assertTrue(ex.getMessage().contains("LIMIT"));

    }

    @Test
    void validJoinColumnsShouldPass() {
        String sql = """
            SELECT u.region, SUM(o.amount)
            FROM users u
            JOIN orders o ON u.user_id = o.user_id
            GROUP BY u.region
        """;
        ParsedSql parsed = parsingService.parse(sql);
        // Should NOT throw
        sqlValidator.validateTables(parsed, schemaReader.getSchema());
        sqlValidator.validateColumns(parsed, schemaReader.getSchema());
    }

    @Test
    void invalidColumnShouldFail() {
        String sql = """
            SELECT u.region, SUM(o.non_existing_column)
            FROM users u
            JOIN orders o ON u.user_id = o.user_id
            GROUP BY u.region
        """;
        ParsedSql parsed = parsingService.parse(sql);

        assertThrows(IllegalArgumentException.class, () -> {
            sqlValidator.validateTables(parsed, schemaReader.getSchema());
            sqlValidator.validateColumns(parsed, schemaReader.getSchema());
        });
    }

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
