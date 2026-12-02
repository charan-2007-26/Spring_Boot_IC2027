package com.example.Day_10_demo.Service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.Day_10_demo.DAO.StudentDAO;
import com.example.Day_10_demo.Model.StudentEntity;

@Service 
public class StudentService {
    private final StudentDAO dao;
    //constructor
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }//display all students
    public List<StudentEntity> getAllStudents() {
        return dao.getAllStudents();
    }
    
    public StudentEntity addStudent(StudentEntity student){
        return dao.saveStudent(student);
    }
    //get student by id
    public StudentEntity getStudentByID(int id){
        return dao.getStudentByID(id);
    }
    //delete by ID
    public void deleteByID(int id){
         dao.deleteByID(id);
    }
    //delete all students
    public void deleteAll(){
        dao.deleteAll();
    }
    //update student by id
    public StudentEntity updateByID(int id,StudentEntity student){
        return dao.updateStudent(id,student);
    }
}
