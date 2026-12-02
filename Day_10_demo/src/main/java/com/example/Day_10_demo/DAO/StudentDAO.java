package com.example.Day_10_demo.DAO;

import org.springframework.stereotype.Component;

import com.example.Day_10_demo.Model.StudentEntity;
import com.example.Day_10_demo.Repository.StudesntRepository;

@Component 
public class StudentDAO {
    private final StudesntRepository repository;
    //constructor

    public StudentDAO(StudesntRepository repository) {
        this.repository = repository;
    }
    // insert a new row into table
    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }
    
}
