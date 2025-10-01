package com.example.ThucHanhConstructorInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private MessageServiceInterface messageServiceInterface;

    @Autowired
    public NotificationController(MessageServiceInterface messageServiceInterface) {
        this.messageServiceInterface = messageServiceInterface;
    }

    @GetMapping("/sendEmail")
    public String sendEmail() {
        return this.messageServiceInterface.sendMessage();
    }

    @GetMapping("/h1")
    public String h1() {
        return messageServiceInterface.toString();
    }
}
