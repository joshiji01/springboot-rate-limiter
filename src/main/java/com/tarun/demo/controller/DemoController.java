package com.tarun.demo.controller;

import com.tarun.demo.service.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
public class DemoController {

    private final JwtService jwtService;

    public DemoController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Rate Limiter";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        String token = jwtService.generateToken(username);

        System.out.println("TOKEN = " + token);

        return token;
    }

}