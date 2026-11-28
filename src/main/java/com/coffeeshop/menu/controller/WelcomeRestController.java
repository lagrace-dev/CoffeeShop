package com.coffeeshop.menu.controller;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.coffeeshop.menu.service.WelcomeService;

@org.springframework.web.bind.annotation.RestController
public class WelcomeRestController {
	@GetMapping("/welcomeh")
    public String getWelcomeM() {
        return "Welcome to API!";
    }
	
	private WelcomeService welcomeService;

    //@Autowired
    public WelcomeRestController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @GetMapping("/welcome")
    public String getWelcomeMessage() {
        return welcomeService.getWelcomeMessage();
    }
    @GetMapping("/w")
    public String home() {
    	return "Welcome to the public page";
    }
    @GetMapping("/secure")
    public String secure() {
    	return "You r viewing a secure page";
    }
    
}
