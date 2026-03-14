package com.example.springsecuritydoblepracice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springsecuritydoblepracice.bean.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{
}
