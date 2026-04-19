package com.urlshortener.analyticsservice.controller;

import com.urlshortener.analyticsservice.model.ClickEvent;
import com.urlshortener.analyticsservice.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    // Click record karo — redirect-service yeh call karega
    @PostMapping("/click/{shortCode}")
    public ResponseEntity<ClickEvent> recordClick(@PathVariable String shortCode) {
        ClickEvent event = analyticsService.recordClick(shortCode);
        return ResponseEntity.ok(event);
    }

    // Saare clicks dekho
    @GetMapping("/clicks/{shortCode}")
    public ResponseEntity<List<ClickEvent>> getClicks(@PathVariable String shortCode) {
        return ResponseEntity.ok(analyticsService.getClicks(shortCode));
    }

    // Total count dekho
    @GetMapping("/count/{shortCode}")
    public ResponseEntity<Map<String, Object>> getCount(@PathVariable String shortCode) {
        long count = analyticsService.getClickCount(shortCode);
        return ResponseEntity.ok(Map.of(
                "shortCode", shortCode,
                "totalClicks", count
        ));
    }
}