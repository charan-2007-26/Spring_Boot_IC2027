package com.example.Day_10_Task_2.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Day_10_Task_2.Model.EmployeeEntity;
import com.example.Day_10_Task_2.Service.EmployeeService;

@RestController 
@RequestMapping ("employees")
public class EmployeeController {
    private final EmployeeService service;
    //Employee Constructor
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }
    //Add new employee to the Database
    @PostMapping ("/addEmployee")
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee){
        return service.addEmployee(employee);
    }
    //display all the students
    @GetMapping ("/displayAll")
    public List<EmployeeEntity> displayAll(){
        return service.displayAll();
    }
    //get employees details by employee id
    @GetMapping ("/{id}")
    public EmployeeEntity employeeByID(@PathVariable int id){
        return service.employeeByID(id);
    }
    //update employee details by  using employee id
    @PutMapping ("/update/{id}")
    public String update(@PathVariable int id,@RequestBody EmployeeEntity employee){
        service.update(id,employee);
        return "Updated successfully";
    }
    //delete employee details by using employee ID
    @DeleteMapping ("/delete/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Deleted Successfully";
    }
    // get employee details by using department
    @GetMapping ("/department/{department}")
    public List<EmployeeEntity> department(@PathVariable String department){
        return service.department(department);
    }


    

    
}
