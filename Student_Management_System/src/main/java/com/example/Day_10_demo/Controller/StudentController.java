package com.example.Day_10_demo.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import com.example.Day_10_demo.Model.StudentEntity;
import com.example.Day_10_demo.Service.StudentService;

@CrossOrigin ("*")
@RestController
@RequestMapping ("/students")

public class StudentController {
   public final StudentService service;
   

    public StudentController(StudentService service) {
    this.service = service;
}

    @GetMapping ("/Students_List")
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }
    // inserting data into database
    @PostMapping ("/Student")
    public StudentEntity addStudent(@RequestBody StudentEntity student){
      return service.addStudent(student);
    }
    //search student by id
    @GetMapping ("/getID/{id}")
    public StudentEntity getStudentByID(@PathVariable int id){
        return service.getStudentByID(id);
    }
    //delete by id
    @DeleteMapping ("Student_ID/{id}")
    public String deleteByID(@PathVariable int  id){
        service.deleteByID(id);
        return "Deleted Successfully";
    }
    //delete all students
    @DeleteMapping ("/delAll")
    public String deleteAll(){
       try {
         service.deleteAll();
        return "Successfully Deleted All Students";
       } catch (Exception e) {
        return "Not found";
       }
    }
    //update student age
    @PutMapping ("/update/{id}")
    public String updateStudent(@PathVariable int id,@RequestBody StudentEntity student){
       service.updateByID(id,student);
       return "Updated Successfull";
    }
}
