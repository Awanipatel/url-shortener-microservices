package com.urlshortener.redirectservice.controller;

import com.urlshortener.redirectservice.service.RedirectService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
public class RedirectController {

    @Autowired
    private RedirectService redirectService;

    @GetMapping("/{shortCode}")
    public void redirect(
            @PathVariable String shortCode,
            HttpServletResponse response) throws IOException {

        // url-service se original URL lo
        String originalUrl = redirectService.getOriginalUrl(shortCode);

        // Browser ko redirect karo
        response.sendRedirect(originalUrl);
    }
}