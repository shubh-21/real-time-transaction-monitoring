package com.example.alert_management_service.repository;

import com.example.alert_management_service.entity.Alert;
import com.example.alert_management_service.entity.AlertStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByStatus(AlertStatus status);
}

