package com.example.Day_10_Tasks.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Day_10_Tasks.Model.StudentEntity;
import com.example.Day_10_Tasks.Service.StudentService;

@CrossOrigin ("*")
@RestController
@RequestMapping ("/students")
public class StudentController {
    private final StudentService service;
    //constructor to load servvice
    public StudentController(StudentService service) {
        this.service = service;
    }
    //Add new student details
    @PostMapping ("/addStudent")
    public StudentEntity addStudent(@RequestBody  StudentEntity student){
        return service.addStudent(student);
    }
    //get student details
    @GetMapping ("/displayAllStudents")
    public List<StudentEntity> displayAll(){
        return service.displayAll();
    }
    //display student details by id
    @GetMapping ("/{id}")
    public StudentEntity getStudentByID(@PathVariable int id){
        return service.getStudentByID(id);
    }
    //Update student details by id
    @PutMapping ("/update/{id}")
    public String updateStudent(@PathVariable int id,@RequestBody StudentEntity student){
       service.updateStudent(id,student);
       return "Updated Successfull";
    }
   //delete student by id
   @DeleteMapping ("/deleteStudent/{id}")
   public void deleteStudent(@PathVariable int id){
     service.deleteStudent(id);
   
   }
   //displaying students by department
   @GetMapping ("department/{department}")
   public List<StudentEntity> studentbyDept(@PathVariable String department){
    return service.studentbyDept(department);
   }
   //get students by fee Status
   @GetMapping ("fee_Status/{feeStatus}")
   public List<StudentEntity> feeStatus(@PathVariable String feeStatus){
    return service.feeStatus(feeStatus);
   }

    
}
