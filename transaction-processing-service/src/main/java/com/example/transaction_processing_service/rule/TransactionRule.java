package com.example.transaction_processing_service.rule;

import com.example.transaction_processing_service.model.TransactionEvent;

public interface TransactionRule {
    boolean matches(TransactionEvent event);
    RuleResult apply(TransactionEvent event);
}

