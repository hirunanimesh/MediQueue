package com.mediQueue.mediQueue_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/doctor")
public class Doctor {
    @GetMapping("/hello")
    public String helloDoctor() {
        return "Hello Doctor";
    }
}
