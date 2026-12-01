package com.example.Day_9_Task_5.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/product")
public class ProductController {
    @GetMapping ("/search")
    String Products(@RequestParam String name){
        return "Containing the Product name : "+name;
    }
    
}
