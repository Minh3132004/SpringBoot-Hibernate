package com.example.ThucHanhThymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class BangCuuChuongController {

    @GetMapping("/BangCuuChuong/{x}")
    public String BangCuuChuong(@PathVariable int x , Model model) {
        model.addAttribute("x", x);
        return "BangCuuChuong";
    }


}
