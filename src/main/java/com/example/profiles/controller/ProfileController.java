package com.example.profiles.controller;

import com.example.profiles.service.MessageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {

    private final MessageService messageService;

    @Value("${message}")
    private String messageFromProperties;

    public ProfileController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/profile/service")
    public String profileService() {
        return messageService.getMessage();
    }

    @GetMapping("/profile/property")
    public String profileProperty() {
        return messageFromProperties;
    }
}
