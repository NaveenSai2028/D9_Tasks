package com.college.student.controller;

import com.college.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101, "Rahul", 21, "Male", "CSE", "rahul@gmail.com", 85.5));
        students.add(new Student(102, "Ananya", 20, "Female", "AI&DS", "ananya@gmail.com", 92.0));
        students.add(new Student(103, "Vikram", 21, "Male", "ECE", "vikram@gmail.com", 72.0));
    }

    // 1. Display all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // 2. Display student by ID (with Challenge 5: proper message if ID does not exist)[cite: 6, 10]
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return "Student with ID " + id + " does not exist";
    }

    // 3. Display students by department
    @GetMapping("/department")
    public List<Student> getStudentsByDepartment(@RequestParam String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }

    // 4. Search students by name
    @GetMapping("/search")
    public List<Student> searchStudentsByName(@RequestParam String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }

    // 5. Display students with marks above minMarks
    @GetMapping("/filter")
    public List<Student> filterStudentsByMarks(@RequestParam double minMarks) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }
        return result;
    }

    // 6. Add a new student (with Challenge 4: prevent duplicate student IDs)[cite: 6, 7, 10]
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student with ID " + student.getStudentId() + " already exists";
            }
        }
        students.add(student);
        return "Student added successfully";
    }

    // 7. Update student details
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());
                return "Student updated successfully";
            }
        }
        return "Student with ID " + id + " not found";
    }

    // 8. Delete student by ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == id) {
                students.remove(i);
                return "Student deleted successfully";
            }
        }
        return "Student with ID " + id + " not found";
    }

    // --- Additional Challenges ---

    // Challenge 1: Count total number of students
    @GetMapping("/count")
    public String getStudentCount() {
        return "Total number of students: " + students.size();
    }

    // Challenge 2: Display students whose marks are above 90
    @GetMapping("/top-scorers")
    public List<Student> getStudentsAbove90() {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }
        return result;
    }

    // Challenge 3: Search students by department and gender
    @GetMapping("/search-by-dept-gender")
    public List<Student> searchByDeptAndGender(@RequestParam String department, @RequestParam String gender) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department) && s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }
        return result;
    }

    // Challenge 6: Display the student with the highest marks
    @GetMapping("/highest-marks")
    public Object getHighestMarksStudent() {
        if (students.isEmpty()) {
            return "No students available";
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getMarks() > top.getMarks()) {
                top = s;
            }
        }
        return top;
    }

    // Challenge 7: Calculate the average marks of all students
    @GetMapping("/average-marks")
    public String getAverageMarks() {
        if (students.isEmpty()) {
            return "Average marks: 0.0";
        }
        double sum = 0;
        for (Student s : students) {
            sum += s.getMarks();
        }
        return "Average marks: " + (sum / students.size());
    }
}