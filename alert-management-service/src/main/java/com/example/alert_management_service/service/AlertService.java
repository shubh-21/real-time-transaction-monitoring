package com.example.alert_management_service.service;

import com.example.alert_management_service.entity.Alert;
import com.example.alert_management_service.entity.AlertStatus;
import com.example.alert_management_service.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository repository;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public List<Alert> getOpenAlerts() {
        return repository.findByStatus(AlertStatus.OPEN);
    }

    public Alert acknowledge(Long id) {
        Alert alert = repository.findById(id).orElseThrow();
        alert.setStatus(AlertStatus.ACKNOWLEDGED);
        return repository.save(alert);
    }

    public Alert resolve(Long id) {
        Alert alert = repository.findById(id).orElseThrow();
        alert.setStatus(AlertStatus.RESOLVED);
        return repository.save(alert);
    }
}

