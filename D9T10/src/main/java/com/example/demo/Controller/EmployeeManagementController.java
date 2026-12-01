package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeManagementController {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeManagementController() {
        employees.add(new Employee(101, "M Naveen Sai", "AI&DS", 75000.0));
        employees.add(new Employee(102, "H Likhith", "IT", 65000.0));
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return "Employee added successfully: " + employee.getName();
    }

    @PutMapping("/{id}")
    public String updateEmployeeSalary(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setSalary(updatedEmployee.getSalary());
                return "Salary updated successfully for Employee ID " + id;
            }
        }
        return "Employee with ID " + id + " not found";
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                return "Employee with ID " + id + " removed successfully";
            }
        }
        return "Employee with ID " + id + " not found";
    }
}