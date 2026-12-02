package com.example.Day_9_Task_6.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/employee")
public class employeeController {

    @GetMapping ("/{id}")
    public String empid(@RequestParam("dep") String dep, @PathVariable int id){
        
        return "Employee Id"+id+"\n Department : "+dep;
    }
   
    
}
