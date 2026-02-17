package com.example.transaction_ingestion_service.controller;

import com.example.transaction_ingestion_service.dto.TransactionRequest;
import com.example.transaction_ingestion_service.service.TransactionProducerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionProducerService producerService;

    public TransactionController(TransactionProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void ingestTransaction(@Valid @RequestBody TransactionRequest request) {
        producerService.publishTransaction(request);
    }
}
