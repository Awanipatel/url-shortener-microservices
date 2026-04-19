package com.urlshortener.urlservice.service;

import com.urlshortener.urlservice.model.UrlMapping;
import com.urlshortener.urlservice.repository.UrlMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlMappingRepository repository;

    // Yeh characters use honge short code mein
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int CODE_LENGTH = 6;

    public UrlMapping createShortUrl(String originalUrl) {

        String shortCode = generateUniqueCode();

        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode(shortCode);

        return repository.save(mapping);
    }

    public UrlMapping getByShortCode(String shortCode) {
        return repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found: " + shortCode));
    }

    private String generateUniqueCode() {
        String code;
        // Tab tak generate karo jab tak unique na mile
        do {
            code = generateRandomCode();
        } while (repository.existsByShortCode(code)); // Already hai toh dobara banao

        return code;
    }

    private String generateRandomCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < CODE_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }

        return sb.toString(); // Example: "aB3xK9"
    }
}