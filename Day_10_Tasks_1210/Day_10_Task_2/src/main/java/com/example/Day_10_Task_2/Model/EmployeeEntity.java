package com.example.Day_10_Task_2.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name = "employees")
public class EmployeeEntity {
    @Id  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
     
    @Column (nullable = false , length = 100)
    private String employeeName;
    @Column (unique = true, length = 100)
    private String email;
    @Column (length = 15)
    private String phoneNumber;
    @Column (nullable = false, length = 100)
    private String designation;
    @Column (nullable = false , length = 100)
    private String department;
    @Column (nullable = false)
    private double salary;
    private LocalDate joiningDate;
     
    //Parameterized constructor
    public EmployeeEntity(Integer id, String employeeName, String email, String phoneNumber, String designation,
            String department, double salary, LocalDate joiningDate) {
        this.id = id;
        this.employeeName = employeeName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }
    //Non parameterized constructor
    public EmployeeEntity() {
    }
    //Getters and Setters
     public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public LocalDate getJoiningDate() {
        return joiningDate;
    }
    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }
    
   

   
    

    
}
