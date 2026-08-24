package com.example.demo.controller;

import com.example.demo.service.ClimaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    private final ClimaService service;

    public Controller(ClimaService service) {
        this.service = service;
    }

    @GetMapping ("/clima")
    public String consultarClima() {
        return service.consultarClima();
    }

}
