package com.example.Day_10_Tasks.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Day_10_Tasks.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
    
    
}
