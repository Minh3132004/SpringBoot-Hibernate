package com.example.ThucHanhConstructorInjection;

import org.springframework.stereotype.Component;

@Component
public class ZaloService implements MessageServiceInterface {

    public ZaloService() {
        System.out.println("Constructor :  "+getClass().getName());
    }

    @Override
    public String sendMessage() {
        return "Zalo message is sending";
    }
}
