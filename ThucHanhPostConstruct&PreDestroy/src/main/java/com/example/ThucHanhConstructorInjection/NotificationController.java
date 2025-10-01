package com.example.ThucHanhConstructorInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private MessageServiceInterface email;

    @Autowired
    public NotificationController(MessageServiceInterface email) {
        this.email = email;
    }

    @GetMapping("/sendEmail")
    public String sendEmail() {
        return this.email.sendMessage();
    }

    @GetMapping("/h1")
    public String h1() {
        return email.toString();
    }
}
