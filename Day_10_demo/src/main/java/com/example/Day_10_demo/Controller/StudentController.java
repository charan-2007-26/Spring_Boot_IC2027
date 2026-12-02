package com.example.Day_10_demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.Day_10_demo.Model.StudentEntity;
import com.example.Day_10_demo.Service.StudentService;

@RestController

public class StudentController {
   public final StudentService service;
   

    public StudentController(StudentService service) {
    this.service = service;
}

    @GetMapping 
    public String name(){
        return "name";
    }
   
    @PostMapping 
    public StudentEntity addStudent(@RequestBody StudentEntity student){
      return service.addStudent(student);
    }
    
}
