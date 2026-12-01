package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 

public class WelcomeController {
    @GetMapping("/welcome")
    public String calling() {
        return "Welcome to Spring Boot Development";
    }
    @GetMapping("/about")
      public String call() {
        return "I'm M Naveen Sai ,Pursing my B.tech 3rd Year in MTEAT with specification AI&DS";
      }
    }
    
    
    

