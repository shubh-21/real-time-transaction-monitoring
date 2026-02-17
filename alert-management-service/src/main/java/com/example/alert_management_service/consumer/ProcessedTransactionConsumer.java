package com.example.alert_management_service.consumer;

import com.example.alert_management_service.entity.Alert;
import com.example.alert_management_service.entity.AlertStatus;
import com.example.alert_management_service.repository.AlertRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ProcessedTransactionConsumer {

    private final AlertRepository alertRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ProcessedTransactionConsumer(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @KafkaListener(topics = "transactions.processed")
    public void consume(String message) throws Exception {
        JsonNode node = objectMapper.readTree(message);

        int riskScore = node.get("riskScore").asInt();

        if (riskScore >= 60) {
            Alert alert = Alert.builder()
                    .transactionId(node.get("transactionId").asText())
                    .userId(node.get("userId").asText())
                    .riskScore(riskScore)
                    .status(AlertStatus.OPEN)
                    .createdAt(Instant.now())
                    .build();

            alertRepository.save(alert);
        }
    }
}

