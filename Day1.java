package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Day1Controller {

    @GetMapping("/hello")
    public String hello() {
        return "this is the first line";
    }
}
