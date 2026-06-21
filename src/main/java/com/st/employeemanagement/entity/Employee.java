package com.st.employeemanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name=("employees"))
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="Employee_Name")
    private String name;
    @Column(name ="Employee_Email",unique = true)
    private  String email;
    @Column(name ="Employee_PhoneNo")
    private  String phone_no;
    @Column(name ="Employee_Department")
    private  String department;
    @Column(name ="Employee_Salary")
    private double salary;
}
