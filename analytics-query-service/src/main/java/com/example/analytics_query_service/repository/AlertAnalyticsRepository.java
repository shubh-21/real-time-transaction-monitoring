package com.example.analytics_query_service.repository;

import com.example.analytics_query_service.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlertAnalyticsRepository extends JpaRepository<Alert, Long> {

    @Query("SELECT COUNT(a) FROM Alert a WHERE a.status = 'OPEN'")
    long countOpenAlerts();

    @Query("SELECT AVG(a.riskScore) FROM Alert a WHERE a.userId = :userId")
    Double averageRiskForUser(String userId);

    List<Alert> findByUserId(String userId);
}

