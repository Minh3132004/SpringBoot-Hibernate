package com.example.ThucHanhConstructorInjection;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class sSMSService implements MessageServiceInterface {
    @Override
    public String sendMessage() {
        return "SMS is sending";
    }
}
