package com.example.echo_service;

import org.springframework.web.bind.annotation.*;

@RestController
public class
EchoController {

    @PostMapping(value = "/echo", consumes = "text/plain", produces = "text/plain")
    public String echo(@RequestBody String body) {
        return body;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }
}
