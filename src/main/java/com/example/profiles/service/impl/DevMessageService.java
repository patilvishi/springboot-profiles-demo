package com.example.profiles.service.impl;

import com.example.profiles.service.MessageService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "This is Development Environment!";
    }
}
