package com.example.analytics_query_service.service;


import com.example.analytics_query_service.entity.Alert;
import com.example.analytics_query_service.repository.AlertAnalyticsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    private final AlertAnalyticsRepository repository;

    public AnalyticsService(AlertAnalyticsRepository repository) {
        this.repository = repository;
    }

    public long getOpenAlertCount() {
        return repository.countOpenAlerts();
    }

    public Double getUserRiskAverage(String userId) {
        return repository.averageRiskForUser(userId);
    }

    public List<Alert> getUserAlerts(String userId) {
        return repository.findByUserId(userId);
    }
}

