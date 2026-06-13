package com.docker.spring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dockerController {

       @Value("${app.message}")
    private String message;

    @GetMapping("/docker")
    public String display()
    {
        return message;
    }
    
}
