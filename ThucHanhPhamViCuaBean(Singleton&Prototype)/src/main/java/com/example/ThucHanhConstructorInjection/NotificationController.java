package com.example.ThucHanhConstructorInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private MessageServiceInterface service1;
    private MessageServiceInterface service2;

    @Autowired
    public NotificationController(MessageServiceInterface service1 , MessageServiceInterface service2) {
        this.service1 = service1;
        this.service2 = service2;
    }

    @GetMapping("/check")
    public String check() {
        return service1 == service2?"Singleton":"Prototype";
    }

    @GetMapping("/sendMessage")
    public String sendMessage() {
        return this.service1.sendMessage();
    }

    @GetMapping("/h1")
    public String h1() {
        return service1.toString() + "------------" + service2.toString();
    }
}

