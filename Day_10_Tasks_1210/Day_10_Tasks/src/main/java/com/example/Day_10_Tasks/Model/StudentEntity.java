package com.example.Day_10_Tasks.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="students")
public class StudentEntity {
    @Id 
    private int id;

    private String student_name;
    private String email;
    private String phone_number;
    private String department;
    private int year;
    private int admission_date;
    //adding getters and setters to accesses
    public int getId() {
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
    public int getAdmission_date() {
        return admission_date;
    }
    public void setAdmission_date(int admission_date) {
        this.admission_date = admission_date;
    }

    
}
