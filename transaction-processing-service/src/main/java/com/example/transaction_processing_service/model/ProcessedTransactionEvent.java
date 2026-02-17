package com.example.transaction_processing_service.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProcessedTransactionEvent {
    private String transactionId;
    private String userId;
    private Double amount;
    private int riskScore;
    private List<String> flags;
}

