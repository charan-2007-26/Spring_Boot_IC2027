package com.example.Day_10_Tasks.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Day_10_Tasks.DAO.StudentDAO;
import com.example.Day_10_Tasks.Model.StudentEntity;

@Service 
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }
    //Adding new student details
    public StudentEntity addStudent(StudentEntity student){
        return dao.addStudent(student);
    }
    //displaying all students list
     public List<StudentEntity> displayAll(){
        return dao.displayAll();
    }
    //display student destails using id
    public StudentEntity getStudentByID(int id){
        return dao.getStudentByID(id);
    }
    //update studednt details by id
    public StudentEntity updateStudent(int id,StudentEntity student){
      return  dao.updateStudent(id,student);
    }
    //delete student using ID
    public void deleteStudent(int id){
     dao.deleteStudent(id);
   }
   //get students by department
   public List<StudentEntity> studentbyDept(String department){
    return dao.studentbyDept(department);
   }
   //get student details by fee status
    public List<StudentEntity> feeStatus(String feeStatus){
    return dao.feeStatus(feeStatus);
   }
}
