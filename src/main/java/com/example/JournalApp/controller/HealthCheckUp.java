package com.example.JournalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckUp {
    @GetMapping("/health-check")
    public  String check(){
        return "Okes";
    }
}
