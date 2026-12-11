package com.example.Day_10_demo.DAO;

import org.springframework.stereotype.Component;

import com.example.Day_10_demo.Model.StudentEntity;
import com.example.Day_10_demo.Repository.StudentRepository;

import java.util.List;

@Component 
public class StudentDAO {
    private final StudentRepository repository;
    //constructor

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }
    // insert a new row into table
    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }
    //display all student records
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }
    //find student details by ID
    public StudentEntity getStudentByID(int id){
        return repository.findById(id).orElse(null);
    }
    //delete student by id
    public void deleteByID(int id){
        repository.deleteById(id);
    }
    //delete all students
    public void deleteAll(){
        repository.deleteAll();
    }
    //update student age
    public StudentEntity updateStudent(int id,StudentEntity student){
        StudentEntity oldData=repository.findById(id).orElse(null);
        oldData.setName(student.getName());
        oldData.setDepartment(student.getDepartment());
        oldData.setAge(student.getAge());
        
        return repository.save(oldData);
    }
}
