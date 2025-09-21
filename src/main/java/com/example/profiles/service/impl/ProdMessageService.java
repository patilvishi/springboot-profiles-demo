package com.example.profiles.service.impl;

import com.example.profiles.service.MessageService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "This is Production Environment!";
    }
}
