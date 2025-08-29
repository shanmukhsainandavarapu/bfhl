package com.example.bfhl.controller;

import com.example.bfhl.model.RequestModel;
import com.example.bfhl.model.ResponseModel;
import com.example.bfhl.service.ApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ApiController {

    @Autowired
    private ApiService apiService;

    // Hosted API route
    @PostMapping("/bfhl")
    public ResponseModel processArray(@RequestBody RequestModel request) {
        return apiService.processRequest(request);
    }
}
