package com.authService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/welcome")
public class WelcomeController {
	
	@GetMapping("/message")
	public String welcome() {
		return "welcome";
	}
	
	@GetMapping("/hello")
	public String hello() {
		return "hello";
	}
	
	@GetMapping("/hi")
	public String hi() {
		return "hi";
	}
	
	@GetMapping("/admin/welcome1")
    public String welcomeAdmin() {
        return "Welcome, Admin!";
    }

}
