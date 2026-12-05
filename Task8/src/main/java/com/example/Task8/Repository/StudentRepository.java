package com.example.Task8.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Task8.Model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
}
