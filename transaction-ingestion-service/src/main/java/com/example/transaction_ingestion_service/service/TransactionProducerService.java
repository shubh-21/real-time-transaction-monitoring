package com.example.transaction_ingestion_service.service;

import com.example.transaction_ingestion_service.dto.TransactionRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransactionProducerService {

    private static final String TOPIC = "transactions.raw";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TransactionProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishTransaction(TransactionRequest request) {
        try {
            String message = objectMapper.writeValueAsString(request);
            kafkaTemplate.send(TOPIC, request.getUserId(), message);
        } catch (Exception e) {
            throw new RuntimeException("Failed to publish transaction", e);
        }
    }
}

