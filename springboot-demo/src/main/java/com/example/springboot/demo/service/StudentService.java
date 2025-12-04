package com.example.springboot.demo.service;

import com.example.springboot.demo.entity.Student;
import com.example.springboot.demo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class StudentService  {
    @Autowired//implementetion is provided by hybernate
    private StudentRepo studentRepo;

    public Optional<Student> getStudentById(int id){
        return studentRepo.findById(id);

    }
}
