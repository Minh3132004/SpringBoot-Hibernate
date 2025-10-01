package com.example.ThucHanhConstructorInjection;

import org.springframework.stereotype.Component;

@Component
public class ZaloService implements MessageServiceInterface {

    @Override
    public String sendMessage() {
        return "Zalo message is sending";
    }
}
