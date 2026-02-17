package com.example.transaction_processing_service.rule;

import com.example.transaction_processing_service.model.TransactionEvent;
import org.springframework.stereotype.Component;

@Component
public class HighAmountRule implements TransactionRule {

    @Override
    public boolean matches(TransactionEvent event) {
        return event.getAmount() > 100000;
    }

    @Override
    public RuleResult apply(TransactionEvent event) {
        return new RuleResult("HIGH_AMOUNT", 40);
    }
}

