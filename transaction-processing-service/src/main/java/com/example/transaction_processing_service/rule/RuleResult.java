package com.example.transaction_processing_service.rule;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RuleResult {
    private String flag;
    private int score;
}

