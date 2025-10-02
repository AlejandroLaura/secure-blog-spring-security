package com.todocode.academy.secure_blog_api.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class HelloController {
    @GetMapping("/public")
    public String publicEndpoint() {
        return "Hola, este endpoint es público 🚀";
    }

    @GetMapping("/private")
    @PreAuthorize("isAuthenticated()")
    public String privateEndpoint() {
        return "Hi! This endpoint has been secured" + ", estás autenticado con Google ✅";
    }
}
