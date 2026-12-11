package com.example.Day_10_Task_2.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Day_10_Task_2.Model.EmployeeEntity;

@Repository 
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Integer>{

    boolean existsByEmail(String email);
    //get employee details by emp[loyee deapartment
    public List<EmployeeEntity>  findByDepartment(String department);

} 
