package com.example.Day_10_Tasks.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="students")
public class StudentEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column (nullable = false)
    private String student_name;
    @Column (nullable = false ,unique = true)
    private String email;
    @Column (nullable = false)
    private String phone_number;
    @Column (nullable = false)
    private String department;
    @Column (nullable = false)
    private int year;
    @Column (nullable = false)
    private LocalDate admission_date;
    
    private String feeStatus;
    //constructor parameterized
    public StudentEntity(Integer id, String student_name, String email, String phone_number, String department, int year,
            LocalDate admission_date, String feeStatus) {
        this.id = id;
        this.student_name = student_name;
        this.email = email;
        this.phone_number = phone_number;
        this.department = department;
        this.year = year;
        this.admission_date = admission_date;
        this.feeStatus = feeStatus;
    }
    //non parameterized
    public StudentEntity() {
    }


    //adding getters and setters to accesses
    public Integer getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    public String getStudent_name() {
        return student_name;
    }
    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone_number() {
        return phone_number;
    }
    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public LocalDate getAdmission_date() {
        return admission_date;
    }
    public void setAdmission_date(LocalDate admission_date) {
        this.admission_date = admission_date;
    }
    public String getFeeStatus() {
        return feeStatus;
    }
    public void setFeeStatus(String feeStatus) {
        this.feeStatus = feeStatus;
    }
    

    
}
