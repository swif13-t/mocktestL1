package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Mock;
import com.example.demo.Service.MockService;

import java.util.List;

@RestController
@RequestMapping("/api/mock")
public class MockController {

    @Autowired
    private MockService mockService;

    @GetMapping("/surge")
    public List<Mock> getSurgeRides() {
        return mockService.getSurgeRides();
    }
}