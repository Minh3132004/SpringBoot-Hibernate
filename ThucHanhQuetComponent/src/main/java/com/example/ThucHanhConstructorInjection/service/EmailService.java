package com.example.ThucHanhConstructorInjection.service;

import com.example.ThucHanhConstructorInjection.application.MessageServiceInterface;
import org.springframework.stereotype.Component;

@Component
public class EmailService implements MessageServiceInterface {

    @Override
    public String sendMessage() {
        return "Email is sending";
    }
}
