package com.example.Day_10_demo.Service;

import org.springframework.stereotype.Service;

import com.example.Day_10_demo.DAO.StudentDAO;
import com.example.Day_10_demo.Model.StudentEntity;

@Service 
public class StudentService {
    private final StudentDAO dao;
    //constructor
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student){
        return dao.saveStudent(student);
    }
}
