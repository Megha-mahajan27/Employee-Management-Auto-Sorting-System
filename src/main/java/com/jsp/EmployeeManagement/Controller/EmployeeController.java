package com.jsp.EmployeeManagement.Controller;



import org.springframework.web.bind.annotation.*;

import com.jsp.EmployeeManagement.Entity.Employee;
import com.jsp.EmployeeManagement.Service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Add Employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

    // Get All Employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return employeeService.updateEmployee(id, employee);
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // Search Employee
    @GetMapping("/search")
    public List<Employee> searchEmployee(@RequestParam String name) {
        return employeeService.searchEmployee(name);
    }

@GetMapping("/filter")
public List<Employee> filterEmployees(
        @RequestParam(required = false) String department,
        @RequestParam(required = false) String designation,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String name) {

    return employeeService.filterEmployees(
            department,
            designation,
            status,
            name
    );
}


    // Auto Sort Employees
    @GetMapping("/sort")
    public List<Employee> sortEmployees(
            @RequestParam(defaultValue = "name") String field,
            @RequestParam(defaultValue = "asc") String direction) {

        return employeeService.sortEmployees(field, direction);
    }
}
