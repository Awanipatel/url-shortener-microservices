package com.urlshortener.analyticsservice.service;

import com.urlshortener.analyticsservice.model.ClickEvent;
import com.urlshortener.analyticsservice.repository.ClickEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private ClickEventRepository repository;

    // Naya click record karo
    public ClickEvent recordClick(String shortCode) {
        ClickEvent event = new ClickEvent();
        event.setShortCode(shortCode);
        return repository.save(event);
    }

    // Ek code ke saare clicks lo
    public List<ClickEvent> getClicks(String shortCode) {
        return repository.findByShortCode(shortCode);
    }

    // Total click count lo
    public long getClickCount(String shortCode) {
        return repository.countByShortCode(shortCode);
    }
}