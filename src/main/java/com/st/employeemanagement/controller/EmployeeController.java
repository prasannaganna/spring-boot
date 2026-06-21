package com.st.employeemanagement.controller;

import com.st.employeemanagement.entity.Employee;
import com.st.employeemanagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    public List<Employee> addEmployee(@RequestBody List<Employee> employees){
        return employeeService.addEmployee(employees);
    }
    @GetMapping
    public List<Employee> getAll(){
        return employeeService.getAll();
    }
    @GetMapping("/{id}")
    public  Optional<Employee> getBYId(@PathVariable long id){
        return employeeService.getById(id);
    }
    @PatchMapping("/{id}")
    public  Employee updateById(@PathVariable long id ,@RequestBody Employee employee){
        return employeeService.update(id, employee);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id){
        employeeService.deleteById(id);
    }
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(@PathVariable String department){
        return employeeService.getByDepartment(department);
    }
}
