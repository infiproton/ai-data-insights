package com.nexacorp.ai.insights.service;

import com.nexacorp.ai.insights.dto.InsightRequest;
import com.nexacorp.ai.insights.dto.InsightResponse;
import org.springframework.stereotype.Service;

@Service
public class InsightService {

    public InsightResponse process(InsightRequest request) {
        return new InsightResponse("to be implemented");
    }

}
