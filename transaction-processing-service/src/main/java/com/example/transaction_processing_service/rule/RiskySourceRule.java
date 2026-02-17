package com.example.transaction_processing_service.rule;

import com.example.transaction_processing_service.model.TransactionEvent;
import org.springframework.stereotype.Component;

@Component
public class RiskySourceRule implements TransactionRule {

    @Override
    public boolean matches(TransactionEvent event) {
        return "CRYPTO".equalsIgnoreCase(event.getSource());
    }

    @Override
    public RuleResult apply(TransactionEvent event) {
        return new RuleResult("RISKY_SOURCE", 30);
    }
}
