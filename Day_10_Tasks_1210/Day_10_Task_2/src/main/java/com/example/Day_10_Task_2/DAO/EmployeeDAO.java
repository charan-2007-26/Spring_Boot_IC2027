package com.example.Day_10_Task_2.DAO;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.Day_10_Task_2.Model.EmployeeEntity;
import com.example.Day_10_Task_2.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }
     public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee){
        return repository.save(employee);
    }
    //display all the employees 
    public List<EmployeeEntity> displayAll(){
        return repository.findAll();
    }
    //get employee by ID
    public EmployeeEntity employeeByID( int id){
        return repository.findById(id).orElse(null);
    }
    //update employee details by using employee ID
    public EmployeeEntity update(int id, EmployeeEntity employee) {
    EmployeeEntity olddata = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

    if (employee.getSalary() <= 0) {
        throw new IllegalArgumentException("Salary must be greater than zero");
    }

    if (employee.getEmail() != null &&
            !employee.getEmail().equalsIgnoreCase(olddata.getEmail()) &&
            repository.existsByEmail(employee.getEmail())) {
        throw new IllegalArgumentException("Email already exists: " + employee.getEmail());
    }

    olddata.setEmployeeName(employee.getEmployeeName());
    olddata.setEmail(employee.getEmail());
    olddata.setPhoneNumber(employee.getPhoneNumber());
    olddata.setDesignation(employee.getDesignation());
    olddata.setDepartment(employee.getDepartment());
    olddata.setSalary(employee.getSalary());
    olddata.setJoiningDate(employee.getJoiningDate());

    return repository.save(olddata);
}
 //delete employee by employee id
    public void delete( int id){
        repository.deleteById(id);
    }
    ////get employee destails by employee id
    public List<EmployeeEntity> department(String department){
        return repository.findByDepartment(department);
    }
    
}
