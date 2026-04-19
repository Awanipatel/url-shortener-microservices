package com.urlshortener.redirectservice.dto;

import lombok.Data;

@Data
public class UrlMappingResponse {
    private Long id;
    private String originalUrl;
    private String shortCode;
    private String createdAt;
    private String expiresAt;
}