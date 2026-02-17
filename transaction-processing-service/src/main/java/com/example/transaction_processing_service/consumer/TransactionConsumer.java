package com.example.transaction_processing_service.consumer;

import com.example.transaction_processing_service.model.ProcessedTransactionEvent;
import com.example.transaction_processing_service.model.TransactionEvent;
import com.example.transaction_processing_service.rule.RuleResult;
import com.example.transaction_processing_service.service.RuleEngine;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TransactionConsumer {

    private static final String OUTPUT_TOPIC = "transactions.processed";

    private final RuleEngine ruleEngine;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TransactionConsumer(RuleEngine ruleEngine,
                               KafkaTemplate<String, String> kafkaTemplate) {
        this.ruleEngine = ruleEngine;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "transactions.raw")
    public void consume(String message) throws Exception {
        TransactionEvent event =
                objectMapper.readValue(message, TransactionEvent.class);

        List<RuleResult> results = ruleEngine.evaluate(event);

        int totalScore = results.stream().mapToInt(RuleResult::getScore).sum();
        List<String> flags = results.stream()
                .map(RuleResult::getFlag)
                .collect(Collectors.toList());

        ProcessedTransactionEvent processed =
                ProcessedTransactionEvent.builder()
                        .transactionId(event.getTransactionId())
                        .userId(event.getUserId())
                        .amount(event.getAmount())
                        .riskScore(totalScore)
                        .flags(flags)
                        .build();

        kafkaTemplate.send(
                OUTPUT_TOPIC,
                event.getUserId(),
                objectMapper.writeValueAsString(processed)
        );
    }
}

