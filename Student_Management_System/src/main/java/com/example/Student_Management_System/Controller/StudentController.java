package com.example.Student_Management_System.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.Day_10_demo.Model.StudentEntity;
import com.example.Day_10_demo.Service.StudentService;

import java.util.List;

@CrossOrigin(
    origins = "*",
    allowedHeaders = "*",
    methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.PUT,
        RequestMethod.DELETE,
        RequestMethod.OPTIONS
    }
)
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/Students_List")
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    @PostMapping("/Student")
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    @GetMapping("/getID/{id}")
    public StudentEntity getStudentByID(@PathVariable("id") int id) {
        return service.getStudentByID(id);
    }

    @DeleteMapping("/Student_ID/{id}")
    public String deleteByID(@PathVariable("id") int id) {
        service.deleteByID(id);
        return "Deleted Successfully";
    }

    @DeleteMapping("/delAll")
    public String deleteAll() {
        try {
            service.deleteAll();
            return "Successfully Deleted All Students";
        } catch (Exception e) {
            return "Not found";
        }
    }

    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable("id") int id, @RequestBody StudentEntity student) {
        service.updateByID(id, student);
        return "Updated Successfull";
    }
}