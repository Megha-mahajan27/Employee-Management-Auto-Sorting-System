package com.jsp.EmployeeManagement.Service;







import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.jsp.EmployeeManagement.Entity.Employee;
import com.jsp.EmployeeManagement.Repository.EmployeeRepository;
import com.jsp.EmployeeManagement.Specification.EmployeeSpecification;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add Employee
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get Employee By ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setEmployeeCode(employee.getEmployeeCode());
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());
        existingEmployee.setStatus(employee.getStatus());

        return employeeRepository.save(existingEmployee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }

    // Search Employee By Name
    public List<Employee> searchEmployees(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }

    // Sort Employees
    public List<Employee> sortEmployees(String field) {
        return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, field));
    }

    // Filter Employees
    public List<Employee> filterEmployees(
            String department,
            String designation,
            String status,
            String name) {

        Specification<Employee> specification = Specification
                .where(EmployeeSpecification.hasDepartment(department))
                .and(EmployeeSpecification.hasDesignation(designation))
                .and(EmployeeSpecification.hasStatus(status))
                .and(EmployeeSpecification.hasName(name));

        return employeeRepository.findAll(specification);
    }
 // Controller-compatible search method
    public List<Employee> searchEmployee(String name) {
        return searchEmployees(name);
    }

    // Controller-compatible sorting method
    public List<Employee> sortEmployees(String field, String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        return employeeRepository.findAll(Sort.by(sortDirection, field));
    }
}

