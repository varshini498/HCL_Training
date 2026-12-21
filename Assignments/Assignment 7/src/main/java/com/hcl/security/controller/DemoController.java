package com.hcl.security.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Public endpoint accessed successfully";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome ADMIN";
    }

    @GetMapping("/student")
    public String studentEndpoint() {
        return "Welcome STUDENT";
    }
}