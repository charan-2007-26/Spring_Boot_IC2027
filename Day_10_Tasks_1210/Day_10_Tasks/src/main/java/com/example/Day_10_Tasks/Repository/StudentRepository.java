package com.example.Day_10_Tasks.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Day_10_Tasks.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
    // Spring Data JPA automatically generates the query from this method name
    List<StudentEntity> findByDepartment(String department);
    // get student details by fee status
    List<StudentEntity> findByFeeStatus(String fee_Status);
   
}
