package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentManagementController {

    @GetMapping
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Displaying student with ID: " + id;
    }

    @PostMapping
    public String createStudent(@RequestBody String studentDetails) {
        return "Student created successfully: " + studentDetails;
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody String studentDetails) {
        return "Student with ID " + id + " updated with details: " + studentDetails;
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student with ID " + id + " deleted successfully";
    }
}