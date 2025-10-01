package com.example.ThucHanhConstructorInjection;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@Lazy
public class EmailService implements MessageServiceInterface {

    public EmailService() {
        System.out.println("Constructor :  "+getClass().getName());
    }

    @Override
    public String sendMessage() {
        return "Email is sending";
    }
}