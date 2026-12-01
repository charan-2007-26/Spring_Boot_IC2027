package com.example.Day_9_Task_1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class WelcomeController {
    @GetMapping ("/Welcome")
     public String welcome(){
        return "Welcome to Spring Boot Development";
     }
    
     @GetMapping ("/about")
     public String about(){
        return "I am Charan , i am from Gandrajupalli ,currently i am pursuing B tech 3rd Year on Computer Science And Engineering at Mtieat Palamaner";
     }
}
