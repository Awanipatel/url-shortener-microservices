package com.urlshortener.analyticsservice.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "click_events")
@Data
public class ClickEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shortCode;      // kaun sa link click hua

    private LocalDateTime clickedAt; // kab click hua

    @PrePersist
    public void prePersist() {
        this.clickedAt = LocalDateTime.now();
    }
}