package com.example.springsecuritydoblepracice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.springsecuritydoblepracice.bean.Student;
import com.example.springsecuritydoblepracice.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/admin")
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/getStudent")
    public List<Student> getMethodName() {
        return studentService.getStudent();
    }

    @PostMapping("/addStudents")
    public void postMethodName(@RequestBody List<Student> student) {
        studentService.addStudents(student);
    }

}
