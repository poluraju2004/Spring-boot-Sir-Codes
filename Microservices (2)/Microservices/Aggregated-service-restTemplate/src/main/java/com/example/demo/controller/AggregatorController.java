package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AggregatorService;

@RestController
public class AggregatorController {

    @Autowired
    private AggregatorService service;

    @GetMapping("/aggregate")
    public Map<String, Object> getData() {

        return service.getUserAndProduct();
    }
}
