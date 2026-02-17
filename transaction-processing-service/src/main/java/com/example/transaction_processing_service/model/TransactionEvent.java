package com.example.transaction_processing_service.model;

import lombok.Data;

@Data
public class TransactionEvent {
    private String transactionId;
    private String userId;
    private Double amount;
    private String currency;
    private String source;
}

