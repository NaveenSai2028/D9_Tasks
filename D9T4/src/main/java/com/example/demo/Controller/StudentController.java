package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String call1() {
        return "Name: M Naveen Sai, Year: 3rd Year B.Tech, College: MTIEAT, Department: AI&DS";
    }

    @GetMapping("/student/name")
    public String call2() {
        return "M Naveen Sai";
    }

    @GetMapping("/student/department")
    public String call3() {
        return "AI&DS";
    }

    @GetMapping("/student/{id}")
    public String call4(@PathVariable int id) {
        return "Student ID: " + id;
    }
}