package com.example.ThucHanhConstructorInjection;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class sSMSService implements MessageServiceInterface {

    public sSMSService() {
        System.out.println("Constructor :  "+getClass().getName());
    }

    @Override
    public String sendMessage() {
        return "SMS is sending";
    }
}
