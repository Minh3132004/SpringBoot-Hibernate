package com.example.ThucHanhConstructorInjection;

import org.springframework.stereotype.Component;

@Component
public class EmailService implements MessageServiceInterface {

    @Override
    public String sendMessage() {
        return "Email is sending";
    }
}
