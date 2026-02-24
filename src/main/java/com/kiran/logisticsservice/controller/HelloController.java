package com.kiran.logisticsservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Logistics Service is Running 🚚";
    }

    @GetMapping("/hello")
    public String hello(){return "Hello World!";}

}
