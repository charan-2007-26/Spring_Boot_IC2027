package com.example.Day_10_Task_2.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.Day_10_Task_2.DAO.EmployeeDAO;
import com.example.Day_10_Task_2.Model.EmployeeEntity;

@Service 
public class EmployeeService {
    private final EmployeeDAO dao;
    //Employee Service constructor

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }
    //add new employee
     public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee){
        return dao.addEmployee(employee);
    }
    //display all the employess
    public List<EmployeeEntity> displayAll(){
        return dao.displayAll();
    }
    //display employee by ID
    public EmployeeEntity employeeByID(int id){
        return dao.employeeByID(id);
    }
    //update employee details by using employee ID
    public void update(int id,EmployeeEntity employee){
        dao.update(id,employee);
       
    }
    //delete employee by employee id
    public void delete( int id){
        dao.delete(id);
    }
    //get employee destails by employee id
    public List<EmployeeEntity> department(String department){
        return dao.department(department);
    }
}
