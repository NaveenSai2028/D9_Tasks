package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String calldetail() {
        return "Name: M Naveen Sai, Year: 3rd Year B.Tech, College: MTIEAT, Department: AI&DS";
    }

    @GetMapping("/student/name")
    public String callName() {
        return "M Naveen Sai";
    }

    @GetMapping("/student/department")
    public String callDepartment() {
        return "AI&DS";
    }
}