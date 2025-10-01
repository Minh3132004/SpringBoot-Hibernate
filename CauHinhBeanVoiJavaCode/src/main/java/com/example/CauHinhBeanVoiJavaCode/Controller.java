package com.example.CauHinhBeanVoiJavaCode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    private Calculator calculator;

    @Autowired
    public Controller(@Qualifier("getCalculator") Calculator calculator){
        this.calculator = calculator;
    }

    @GetMapping("/canBacHai")
    public String canBacHai(@RequestParam("value") double variable){
        return calculator.canBacHai(variable) + "  ";
    }

    @GetMapping("/binhPhuong")
    public double binhPhuong(@RequestParam("value") double variable){
        return calculator.binhPhuong(variable);
    }

}
