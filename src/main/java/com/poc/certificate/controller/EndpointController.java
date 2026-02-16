package com.poc.certificate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EndpointController {

    @GetMapping("/endpoint")
    public String getEndpoint() {
        return "Hello from EndpointController";
    }
}
