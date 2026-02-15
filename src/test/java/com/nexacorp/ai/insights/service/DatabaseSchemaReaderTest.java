package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DatabaseSchemaReaderTest {

    @Autowired
    private DatabaseSchemaReader schemaReader;

    @Test
    void shouldPrintDatabaseSchema() {
        DatabaseSchema schema = schemaReader.getSchema();

        System.out.println("\n\n===== GENERATED SCHEMA =====\n");
        System.out.println(schema);
    }
}
