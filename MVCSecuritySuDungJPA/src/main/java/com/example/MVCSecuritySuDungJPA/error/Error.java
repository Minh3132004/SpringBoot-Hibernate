package com.example.MVCSecuritySuDungJPA.error;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Error {
    @GetMapping("/showPage403")
    public String showPage403() {
        return "error403Page";
    }
}
