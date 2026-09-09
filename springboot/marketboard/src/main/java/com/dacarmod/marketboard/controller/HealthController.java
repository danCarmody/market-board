package com.dacarmod.marketboard.controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController

public class HealthController {

    @GetMapping("/health")

    public String health() {

        return "FFXIV Market API is running";

    }

}