package com.example.springsecuritydoblepracice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsecuritydoblepracice.bean.Student;
import com.example.springsecuritydoblepracice.repository.StudentRepo;

@Service
public class StudentService {

    private final StudentRepo studentRepo;
    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> getStudent() {
        return studentRepo.findAll();
    }

    public void addStudents(List<Student> students){
        studentRepo.saveAll(students);
    }

}
