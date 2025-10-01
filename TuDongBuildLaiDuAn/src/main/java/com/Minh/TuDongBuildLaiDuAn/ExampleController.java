package com.Minh.TuDongBuildLaiDuAn;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleController {

    @GetMapping("/example")
    public String example() {
        return "Hello Minh";
    }

    @GetMapping("/h2")
    public String h2() {
        return "H2 123456";
    }
}
