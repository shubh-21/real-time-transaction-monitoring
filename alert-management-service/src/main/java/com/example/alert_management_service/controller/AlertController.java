package com.example.alert_management_service.controller;

import com.example.alert_management_service.entity.Alert;
import com.example.alert_management_service.service.AlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @GetMapping
    public List<Alert> getOpenAlerts() {
        return service.getOpenAlerts();
    }

    @PostMapping("/{id}/ack")
    public Alert acknowledge(@PathVariable Long id) {
        return service.acknowledge(id);
    }

    @PostMapping("/{id}/resolve")
    public Alert resolve(@PathVariable Long id) {
        return service.resolve(id);
    }
}
