package com.jsp.EmployeeManagement.Specification;




import com.jsp.EmployeeManagement.Entity.Employee;

import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> hasDepartment(String department) {
        return (root, query, criteriaBuilder) -> {
            if (department == null || department.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("department")),
                    department.toLowerCase()
            );
        };
    }

    public static Specification<Employee> hasDesignation(String designation) {
        return (root, query, criteriaBuilder) -> {
            if (designation == null || designation.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("designation")),
                    designation.toLowerCase()
            );
        };
    }

    public static Specification<Employee> hasStatus(String status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null || status.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("status")),
                    status.toLowerCase()
            );
        };
    }

    public static Specification<Employee> hasName(String name) {
        return (root, query, criteriaBuilder) -> {
            if (name == null || name.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")),
                    "%" + name.toLowerCase() + "%"
            );
        };
    }
}
