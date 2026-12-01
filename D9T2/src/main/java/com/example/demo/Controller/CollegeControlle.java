package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping("/teacher")
  public class CollegeControlle {
@PutMapping ("/college")
    public String calling() {
        return "Mother Theresa Institute of Engineering & Technology";
    }
@PutMapping ("/department")
    public String calling1() {
        return "AI&DS";
    }
      @RequestMapping("/college")
    @PutMapping ("/course")
    public String calling2() {
        return "B-Tech";
    }
}
   