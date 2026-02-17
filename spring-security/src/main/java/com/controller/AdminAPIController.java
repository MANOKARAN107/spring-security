package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/api/")
public class AdminAPIController {

    @GetMapping("/get")
    public ResponseEntity<?> getData() {
        return ResponseEntity.ok(SecurityContextHolder.getContext().getAuthentication());
    }
}
