package com.jsp.EmployeeManagement.Repository;





import com.jsp.EmployeeManagement.Entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface EmployeeRepository extends
        JpaRepository<Employee, Long>,
        JpaSpecificationExecutor<Employee> {

    boolean existsByEmail(String email);

    List<Employee> findByNameContainingIgnoreCase(String name);
}



