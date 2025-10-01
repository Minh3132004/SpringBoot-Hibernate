package com.example.ThucHanhConstructorInjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailService implements MessageServiceInterface {

    @Override
    public String sendMessage() {
        return "Email is sending";
    }
}
