package com.st.employeemanagement.repository;

import com.st.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    // get the employees  under java department
    public List<Employee> findByDepartment(String department);
    public Employee findByEmail(String email);
}
