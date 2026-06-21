package com.st.employeemanagement.service;

import com.st.employeemanagement.entity.Employee;
import com.st.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    //save the list of the students at a time
    public List<Employee> addEmployee(List<Employee>  employees){
        for (Employee employee : employees) {
            Employee existingEmployee =
                    employeeRepository.findByEmail(employee.getEmail());

            if (existingEmployee != null) {
                throw new RuntimeException("Email already exists");
            }
        }

        return employeeRepository.saveAll(employees);
    }
    public List<Employee> getAll(){
        return employeeRepository.findAll();
    }
    public Optional<Employee> getById(long id){
        return employeeRepository.findById(id);
    }
    public Employee update( long id,Employee employee){
        //check the employee with id  use the method which is already decleared
        Employee employeeExist = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("employee not found"));

        employeeExist.setName(employee.getName());
        employeeExist.setEmail(employee.getEmail());

        return  employeeRepository.save(employeeExist);
    }
    public void deleteById(long id){
        employeeRepository.deleteById(id);
    }
    public  List<Employee> getByDepartment(String Department){
        return employeeRepository.findByDepartment(Department);
    }
}
