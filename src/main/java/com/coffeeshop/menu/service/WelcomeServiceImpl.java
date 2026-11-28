package com.coffeeshop.menu.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeServiceImpl implements WelcomeService {

    @Override
    public String getWelcomeMessage() {
        return "Welcome to the Spring Boot REST API!";
    }
}