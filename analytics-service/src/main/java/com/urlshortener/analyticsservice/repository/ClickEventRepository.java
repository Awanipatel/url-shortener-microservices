package com.urlshortener.analyticsservice.repository;

import com.urlshortener.analyticsservice.model.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {

    // Ek short code ke saare clicks lo
    List<ClickEvent> findByShortCode(String shortCode);

    // Count karo kitni baar click hua
    long countByShortCode(String shortCode);
}