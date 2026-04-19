package com.urlshortener.redirectservice.service;

import com.urlshortener.redirectservice.dto.UrlMappingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RedirectService {

    // application.properties se value automatically aayegi
    @Value("${url.service.base-url}")
    private String urlServiceBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getOriginalUrl(String shortCode) {

        // url-service ko call karo
        String apiUrl = urlServiceBaseUrl + "/api/urls/" + shortCode;

        // Response lo
        UrlMappingResponse response = restTemplate.getForObject(
                apiUrl,
                UrlMappingResponse.class
        );

        if (response == null || response.getOriginalUrl() == null) {
            throw new RuntimeException("URL not found: " + shortCode);
        }

        return response.getOriginalUrl();
    }
}