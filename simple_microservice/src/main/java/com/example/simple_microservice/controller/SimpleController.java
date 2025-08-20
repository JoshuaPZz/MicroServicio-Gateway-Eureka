package com.example.simple_microservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/simple")
public class SimpleController {

    @RequestMapping("/hola")
    public String greet() {
        return "Hola mi elmano desde el microservicio simple";
    }

}
