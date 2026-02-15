package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.DatabaseSchema;
import org.springframework.stereotype.Service;

@Service
public class CachedSchemaReader {

    private final DatabaseSchema cachedSchema;

    public CachedSchemaReader(DatabaseSchemaReader schemaReader) {
        this.cachedSchema = schemaReader.getSchema();
        System.out.println("Schema loaded into memory once at startup.");
    }

    public DatabaseSchema getSchema() {
        return cachedSchema;
    }
}
