package com.divyansh.fullstacklabs.ci_cd_springboot.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class WelcomeController {
    @GetMapping
    public ResponseEntity<String> welcome(){
        return ResponseEntity.ok("Welcome to Spring Boot Application from GCP VM");
    }
}
