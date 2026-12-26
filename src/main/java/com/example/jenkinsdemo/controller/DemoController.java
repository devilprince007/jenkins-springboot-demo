package com.example.jenkinsdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        String s = "Yash";
        return Map.of("message", "Hello! Your Spring Boot app was built with Jenkins.");
    }

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
                "application", "jenkins-springboot-demo",
                "status", "UP"
        );
    }
}
