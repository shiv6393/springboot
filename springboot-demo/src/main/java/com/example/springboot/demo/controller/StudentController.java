package com.example.springboot.demo.controller;

import com.example.springboot.demo.entity.Student;
import com.example.springboot.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class StudentController {
    @Autowired
    private StudentService service;
    @GetMapping("students/{id}")
    private ResponseEntity<?> StudentById(@PathVariable int id) {
       Optional<Student>student=service.getStudentById(id);
       if(student.isPresent())return ResponseEntity.ok(student.get());
       else return ResponseEntity.status(HttpStatus.NOT_FOUND).
               body("Student not found with iad "+ id);

        

    }
}
