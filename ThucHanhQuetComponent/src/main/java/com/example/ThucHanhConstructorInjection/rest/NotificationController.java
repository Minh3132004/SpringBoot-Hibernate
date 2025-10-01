package com.example.ThucHanhConstructorInjection.rest;

import com.example.ThucHanhConstructorInjection.application.MessageServiceInterface;
import com.example.ThucHanhConstructorInjection.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private MessageServiceInterface service;

    @Autowired
    public NotificationController(MessageServiceInterface service) {
        this.service = service;
    }

    @GetMapping("/sendEmail")
    public String sendEmail() {
        return this.service.sendMessage();
    }

}
