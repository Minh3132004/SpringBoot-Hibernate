package com.example.ThucHanhConstructorInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private MessageServiceInterface service;

    @Autowired
    public NotificationController(@Qualifier("zaloService") MessageServiceInterface service) {
        this.service = service;
    }

    @GetMapping("/sendMessage")
    public String sendMessage() {
        return this.service.sendMessage();
    }

    @GetMapping("/h1")
    public String h1() {
        return service.toString();
    }


}
