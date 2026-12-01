package com.example.Day_9_Task_4.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {
    @GetMapping ("/student/{id}")
    int StudentID(@PathVariable int id){
       return id;
    }
    
}
