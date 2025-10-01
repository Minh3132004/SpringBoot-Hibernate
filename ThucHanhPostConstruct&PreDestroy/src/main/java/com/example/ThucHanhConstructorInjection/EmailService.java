package com.example.ThucHanhConstructorInjection;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class EmailService implements MessageServiceInterface {
    @PostConstruct
    public void init() {
        System.out.println("Doan code nay duoc run sau khi tao : "+getClass().getName());
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Doan code duoc run truoc khi huy bo");
    }

    public EmailService() {
        System.out.println(getClass().getName());
    }

    @Override
    public String sendMessage() {
        return "Email is sending";
    }
}
