package com.example.Day_10_Tasks.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Day_10_Tasks.Model.StudentEntity;
import com.example.Day_10_Tasks.Repository.StudentRepository;
@Component 
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }
    //Adding new student details
    public StudentEntity addStudent(StudentEntity student){
        return repository.save(student);
    }
    //displaying all student details
     public List<StudentEntity> displayAll(){
        return repository.findAll();
    }
     
     //display student destails using id
    public StudentEntity getStudentByID(int id){
        return repository.findById(id).orElse(null);
    }
     //update studednt details by id
    public StudentEntity updateStudent(int id,StudentEntity student){
        StudentEntity newData=repository.findById(id).orElse(null);
        newData.setStudent_name(student.getStudent_name());
        newData.setEmail(student.getEmail());
        newData.setPhone_number(student.getPhone_number());
        newData.setDepartment(student.getDepartment());
        newData.setYear(student.getYear());
        newData.setAdmission_date(student.getAdmission_date());
        newData.setFeeStatus(student.getFeeStatus());
      return  repository.save(newData);
    }
    //delete student using ID
    public void deleteStudent(int id){
    repository.deleteById(id);
   }
   //get student by department
   public List<StudentEntity> studentbyDept(String department){
    return repository.findByDepartment(department);

   }
   //get studesnts by fee status
    public List<StudentEntity> feeStatus(String feeStatus){
    return repository.findByFeeStatus(feeStatus);
   }
    
}
