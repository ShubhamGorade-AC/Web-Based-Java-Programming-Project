package com.sbproject.safejourney.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {
    @GetMapping({"/", "/login"})
    public String loginPage() { return "login"; }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @GetMapping("/dashboard")
    public String dashboardPage() { return "dashboard"; }

    @GetMapping("/track/{token}")
    public String trackingPage(@PathVariable String token) { return "track"; }
}
