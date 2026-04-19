package com.urlshortener.urlservice.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "url_mappings")
@Data  // Lombok — getter/setter automatically ban jaate hain
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String originalUrl;   // Amazon wala lamba URL

    @Column(unique = true, nullable = false)
    private String shortCode;     // "aB3xK9"

    private LocalDateTime createdAt;

    private LocalDateTime expiresAt; // Optional: kab expire hoga

    @PrePersist  // Save hone se pehle automatically chalega
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusDays(30); // 30 din baad expire
    }
}