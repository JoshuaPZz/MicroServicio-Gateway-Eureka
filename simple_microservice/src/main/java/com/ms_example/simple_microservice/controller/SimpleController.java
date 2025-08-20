package com.ms_example.simple_microservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/simple")
public class SimpleController {
    @GetMapping("/hola")
    public String getMethodName() {
        return "Hola mundo";
    }
    
}
