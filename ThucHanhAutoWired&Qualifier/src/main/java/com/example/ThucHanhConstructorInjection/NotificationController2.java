package com.example.ThucHanhConstructorInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController2 {
    private MessageServiceInterface emailService;
    private MessageServiceInterface sSMSService;
    private MessageServiceInterface zaloService;

    @Autowired
    public NotificationController2(@Qualifier("emailService") MessageServiceInterface emailService,@Qualifier("sSMSService") MessageServiceInterface sSMSService,@Qualifier("zaloService") MessageServiceInterface zaloService) {
        this.emailService = emailService;
        this.sSMSService = sSMSService;
        this.zaloService = zaloService;
    }

    @GetMapping("/sendSSMSMessage")
    public String sendSSMSService() {
        return sSMSService.sendMessage();
    }

    @GetMapping("/sendEmailMessage")
    public String sendemailService() {
        return emailService.sendMessage();
    }

    @GetMapping("/sendZaloMessage")
    public String sendZaloService() {
        return zaloService.sendMessage();
    }
}
