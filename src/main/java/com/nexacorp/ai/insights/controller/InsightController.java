package com.nexacorp.ai.insights.controller;

import com.nexacorp.ai.insights.dto.InsightRequest;
import com.nexacorp.ai.insights.dto.InsightResponse;
import com.nexacorp.ai.insights.service.InsightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
class InsightController {

    private final InsightService insightService;

    @PostMapping("/insight")
    public InsightResponse analyze(@RequestBody InsightRequest request) {
        return insightService.process(request);
    }
}
