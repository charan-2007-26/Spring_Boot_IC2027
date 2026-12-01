package com.example.Day_9_Task_3.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {
    @GetMapping ("/student")
    String Student(){
        return "Student Details";
    }
    @GetMapping ("/Student/{name}")
    String StudName(@PathVariable String name){
        return name;
    }
    @GetMapping ("/St_udent/{dept}")
    String department(@PathVariable String dept){
        return dept;
    }
}
