package com.example.Day_9_Task_2.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/college")
public class CollegeController {
    @GetMapping ("/college/{college}")
    String Collegename(@PathVariable String college){
      return college;
    }
    
    @GetMapping ("/department/{dept}")
    String Department(@PathVariable String dept){
        return dept;
    }
    @GetMapping ("/Course/{course}")
    String course(@PathVariable String course){
        return course;
    }
    
}
