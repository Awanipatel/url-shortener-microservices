package com.urlshortener.urlservice.controller;

import com.urlshortener.urlservice.dto.UrlRequest;
import com.urlshortener.urlservice.model.UrlMapping;
import com.urlshortener.urlservice.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/urls")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping
    public ResponseEntity<UrlMapping> createShortUrl(@RequestBody UrlRequest request) {
        UrlMapping mapping = urlService.createShortUrl(request.getOriginalUrl());
        return ResponseEntity.ok(mapping);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<UrlMapping> getUrl(@PathVariable String shortCode) {
        UrlMapping mapping = urlService.getByShortCode(shortCode);
        return ResponseEntity.ok(mapping);
    }
}