package com.rahul.filterDemo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("demo/api")
public class DemoController {

    @GetMapping("/greet")
    public String greet()
    {
        return "Hello Welcome to the Application..";
    }
}
