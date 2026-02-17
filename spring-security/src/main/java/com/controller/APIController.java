package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class APIController {

    @GetMapping("/get")
    public ResponseEntity<?> getSecurityContext() {
        return ResponseEntity.ok(SecurityContextHolder.getContext().getAuthentication());
    }
}
