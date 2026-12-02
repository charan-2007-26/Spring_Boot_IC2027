package com.example.Day9Task7.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/Calculator")
public class CalculatorController {
    @GetMapping ("/add")
    String add(@RequestParam int a,@RequestParam int b){
        return "Addition : "+(a+b);
    }
    @GetMapping ("/multiply")
    String multiply(@RequestParam int c,@RequestParam int d){
        return "Multiplication : "+(c*d);
    }
    
}
