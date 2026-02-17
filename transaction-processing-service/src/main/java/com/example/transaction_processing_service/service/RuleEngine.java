package com.example.transaction_processing_service.service;

import com.example.transaction_processing_service.model.TransactionEvent;
import com.example.transaction_processing_service.rule.RuleResult;
import com.example.transaction_processing_service.rule.TransactionRule;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RuleEngine {

    private final List<TransactionRule> rules;

    public RuleEngine(List<TransactionRule> rules) {
        this.rules = rules;
    }

    public List<RuleResult> evaluate(TransactionEvent event) {
        List<RuleResult> results = new ArrayList<>();

        for (TransactionRule rule : rules) {
            if (rule.matches(event)) {
                results.add(rule.apply(event));
            }
        }
        return results;
    }
}
