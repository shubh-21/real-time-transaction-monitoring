package com.example.analytics_query_service.controller;


import com.example.analytics_query_service.entity.Alert;
import com.example.analytics_query_service.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @GetMapping("/alerts/open-count")
    public Map<String, Long> openAlerts() {
        return Map.of("openAlerts", service.getOpenAlertCount());
    }

    @GetMapping("/users/{userId}/risk-average")
    public Map<String, Double> userRisk(@PathVariable String userId) {
        return Map.of("averageRiskScore", service.getUserRiskAverage(userId));
    }

    @GetMapping("/users/{userId}/alerts")
    public List<Alert> userAlerts(@PathVariable String userId) {
        return service.getUserAlerts(userId);
    }
}

