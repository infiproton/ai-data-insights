package com.nexacorp.ai.insights.validation;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SqlParsingServiceTest {
    @Autowired
    private SqlParsingService sqlParsingService;

    @Test
    void testParsing() {
        String sql = """
            SELECT  region, SUM(amount)
            FROM orders
            GROUP BY region
        """;
        ParsedSql parsed = sqlParsingService.parse(sql);

        System.out.println(parsed.getStatementType());
        System.out.println(parsed.getTables());
        System.out.println(parsed.getColumns());

    }
}
