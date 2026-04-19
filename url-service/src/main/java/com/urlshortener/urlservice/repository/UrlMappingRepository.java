package com.urlshortener.urlservice.repository;

import com.urlshortener.urlservice.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    // Spring khud SQL likhega: SELECT * FROM url_mappings WHERE short_code = ?
    Optional<UrlMapping> findByShortCode(String shortCode);

    // Check karo ki short code already exist toh nahi karta
    boolean existsByShortCode(String shortCode);
}